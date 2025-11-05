package Ztesting;

import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.dnd.*;
import java.io.*;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.*;

public class DragAndDropApp extends JFrame {
    private JList<String> fileList;
    private DefaultListModel<String> listModel;
    private File directory;

    public DragAndDropApp(String folderPath) {
        directory = new File(folderPath);
        listModel = new DefaultListModel<>();

        // Load files with numeric prefixes
        loadFiles();

        // Set up the JFrame
        setTitle("Drag and Drop File Rearranger");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Set up JList
        fileList = new JList<>(listModel);
        fileList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        fileList.setDragEnabled(true);
        fileList.setDropMode(DropMode.INSERT);
        fileList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                // Set padding around the label (item)
                label.setFont(new Font("Arial", Font.PLAIN, 26));  // Set the font size if needed
                label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));  // Top, Left, Bottom, Right padding

                return label;
            }
        });

        // Add Drag and Drop Support
        new DropTarget(fileList, new DropTargetAdapter() {
            public void drop(DropTargetDropEvent e) {
                try {
                    e.acceptDrop(DnDConstants.ACTION_COPY);
                    Transferable transferable = e.getTransferable();
                    if (transferable.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                        String droppedFiles = (String) transferable.getTransferData(DataFlavor.stringFlavor);
                        if (droppedFiles != null && !droppedFiles.isEmpty()) {
                            Point dropPonit = e.getLocation();
                            int indexAtDrop = fileList.locationToIndex(dropPonit);
                            rearrangeFiles(droppedFiles, indexAtDrop);  // Rearrange files based on the first dropped file
                            
                            System.out.println("indexAtDrop: " + indexAtDrop);
                            System.out.println("Here");
                            System.out.println(droppedFiles);
                        }
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }

            // private int previousIndex = 0;
            // public void dragOver(DropTargetDragEvent e) {
            //     Point dragPoint = e.getLocation();
            //     int index = fileList.locationToIndex(dragPoint);
            //     if(previousIndex != index) {
            //         listModel.removeElement("");
            //         listModel.add(index, "");
            //     } else {
            //         previousIndex = index;
            //     }
                
            // }

            // public void dragExit(DropTargetDragEvent e) {
            //     int index = fileList.locationToIndex(e.getLocation());
            //     listModel.removeElement("");
            // }
        });

        // Scroll pane for JList
        JScrollPane scrollPane = new JScrollPane(fileList);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadFiles() {
        // Load the files from the directory
        File[] files = directory.listFiles();
        System.out.println("files.size(): " + files.length);
        listModel.clear();
        if (files != null) {
            Arrays.sort(files, Comparator.comparing(File::getName));
            for (File file : files) {
                listModel.addElement(file.getName());
            }
        }
    }

    private void rearrangeFiles(String draggedFile, int dropIndex) throws Exception{
        // Get all the file names
        List<String> allFiles = Arrays.asList(directory.listFiles()).stream().map(f -> f.getName()).collect(Collectors.toList());
        int draggedFileIndex = allFiles.indexOf(draggedFile);
        allFiles.remove(draggedFileIndex);
        allFiles.add(dropIndex, draggedFile);
        
        // Update the file names with new prefixes (e.g., 001, 002, etc.)
        for (int i = 0; i < allFiles.size(); i++) {
            String file = allFiles.get(i);
            String newName = "";
            if(file.charAt(0) == 'J') newName = "J" + getPrefix(i) + file.substring(4);
            else newName = getPrefix(i) + file.substring(3);  // Example: 001_filename.txt
            File newFile = new File(directory, newName);
            File oldFile = new File(directory, file);
            oldFile.renameTo(newFile);  // Rename the file
        }

        // Reload the files in the new order
        loadFiles();
    }
    private String getPrefix(int i) {
        if(i < 9)return "00" + Integer.toString(i + 1);
        if(i < 99) return "0" + Integer.toString(i + 1);
        return Integer.toString(i + 1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            String folderPath = "C:\\Users\\krish\\Programming\\VisualProjects\\AddFolderToWorkSpace\\leetcode\\arrays\\2Pointer";  // Change to your folder path
            new DragAndDropApp(folderPath).setVisible(true);
        });
    }
}
