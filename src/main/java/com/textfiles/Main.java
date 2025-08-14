package com.textfiles;

import java.io.File;

public class Main {

    /*Create foldepublic static void createFolder(String folderpath) {
        File folder = new File(folderpath);
        if (!folder.exists()) {
            folder.mkdir();
            System.out.println("Folder created: " + folderpath);
        }
    }*/

    //Create folder
    public static void createFolder(String folderpath){
        File folder = new File(folderpath);
        if(!folder.exists())
        {
            folder.mkdir();
            System.out.println("Folder created:" +folderpath);
        }
    }

    //check if folder exist
    /*public static boolean checkFolderExist(String folderpath) {
        File folder = new File(folderpath);
        return folder.exists();
    }*/

    public static boolean checkFolderExist(String folderpath){
        File folder = new File(folderpath);
        return folder.exists();
    }

    //rename a folder
    /*public static void renameFolder(String oldPath, String newPath)
    {
        File oldFolder = new File(oldPath);
        File newFolder = new File(newPath);

        if(oldFolder.exists())
        {
            oldFolder.renameTo(newFolder);
            System.out.println("Folder renamed to:" + newPath);
        }
    }*/

    public static void renameFolder(String oldPath, String newPath)
    {
        File oldFolder = new File(oldPath);
        File newFolder = new File(newPath);

        if (oldFolder.exists())
        {
            oldFolder.renameTo(newFolder);
            System.out.println("Folder renamed to:" +newPath);
        }
    }

    //Delete the folder

  /*  public static void deleteFolder(String folderpath)
    {
        File folder = new File(folderpath);
        if(folder.exists())
        {
            for(File file:folder.listFiles()) {
                file.delete();
            }
            folder.delete();
            System.out.println("Folder deleted:"+folderpath);
        }
    } */

    //Delete the folder

    public static void deleteFolder(String folderpath)
    {
        File folder = new File(folderpath);
        if(folder.exists())
        {
            for(File file:folder.listFiles()){
                file.delete();
            }
            folder.delete();
            System.out.println("Folder deleted:"+folderpath);
        }
    }

    public static void main(String[] args) {
        String folderpath = "C:\\myfiles";
        createFolder(folderpath);
        //boolean folderExists = checkFolderExist(folderpath);
        //System.out.println("Folder Exists:" +folderExists);
        //String newfolderpath = "C:\\myfile1";
        //renameFolder(folderpath, newfolderpath);
        //deleteFolder(folderpath);
    }
}