package org.example;

import java.util.ArrayList;

public class avlTree {

        Node root;

        // Get the height of the node
        int height(Node node) {
            if (node == null)
                return 0;
            return node.height;
        }

        // Get maximum of two integers
        int max(int a, int b) {
            return (a > b) ? a : b;
        }

        // Right rotate subtree rooted with node
        Node rightRotate(Node node) {
            Node leftChild = node.left;
            Node temp = leftChild.right;

            // Perform rotation
            leftChild.right = node;
            node.left = temp;

            // Update heights
            node.height = max(height(node.left), height(node.right)) + 1;
            leftChild.height = max(height(leftChild.left), height(leftChild.right)) + 1;

            // Return new root
            return leftChild;
        }

        // Left rotate subtree rooted with node
        Node leftRotate(Node node) {
            Node rightChild = node.right;
            Node temp = rightChild.left;

            // Perform rotation
            rightChild.left = node;
            node.right = temp;

            // Update heights
            node.height = max(height(node.left), height(node.right)) + 1;
            rightChild.height = max(height(rightChild.left), height(rightChild.right)) + 1;

            // Return new root
            return rightChild;
        }

        // Get balance factor of node
        int getBalance(Node node) {
            if (node == null)
                return 0;
            return height(node.left) - height(node.right);
        }

        public void insert(int i){
            root = insert(root, i);
        }
        
        // Insert a key into the AVL tree and return the new root of the subtree
        public Node insert(Node root, int key) {
            if (root == null){
                root = new Node(key);
                return root;
            }

            if (key < root.key){
                root.left = insert(root.left, key);
            }else if (key > root.key){
                root.right = insert(root.right, key);
            }else{
                return root;
            }

            // Update height of root
            root.height = 1 + max(height(root.left), height(root.right));

            // Get balance factor
            int balance = getBalance(root);

            // Left Left Case
            if (balance > 1 && key < root.left.key)
                return rightRotate(root);

            // Right Right Case
            if (balance < -1 && key > root.right.key)
                return leftRotate(root);

            // Left Right Case
            if (balance > 1 && key > root.left.key) {
                root.left = leftRotate(root.left);
                return rightRotate(root);
            }

            // Right Left Case
            if (balance < -1 && key < root.right.key) {
                root.right = rightRotate(root.right);
                return leftRotate(root);
            }

            return root;
        }

        void delete(int key){
            root = delete(root, key);
        }
        
        Node delete(Node root, int key){
            if(root == null){
                return root;
            }

            if (key < root.key){
                root.left = delete(root.left, key);
            }else if (key > root.key){
                root.right = delete(root.right, key);
            }else{
                if(root.left == null){
                    return root.right;
                }else if(root.right == null){
                    return root.left;
                }
                root.key = minValue(root.right);

                root.right = delete(root.right, root.key);

                int balance = getBalance(root);

                // Left Left Case
                if (balance > 1 && key < root.left.key)
                    return rightRotate(root);

                // Right Right Case
                if (balance < -1 && key > root.right.key)
                    return leftRotate(root);

                // Left Right Case
                if (balance > 1 && key > root.left.key) {
                    root.left = leftRotate(root.left);
                    return rightRotate(root);
                }

                // Right Left Case
                if (balance < -1 && key < root.right.key) {
                    root.right = rightRotate(root.right);
                    return leftRotate(root);
                }
            }
            return root;
        }

        int minValue(Node root) {
            int minv = root.key;
            while (root.left != null) {
                minv = root.left.key;
                root = root.left;
            }
            return minv;
        }

        ArrayList<String> makeList(Node root){
            ArrayList<String> nodes = new ArrayList<String>(); //The return array
            int maxHeight = height(root); //Number of recursions down the branch of the tree root
            int height = 1; //Assist variable in recursion
            ArrayList<String> nodes2 = pOList(root, height, maxHeight); //The recursion method itself
            ArrayList<String> searchNodes = new ArrayList<String>(); //A filter of sorts, explained later
            for(int i = 1; i < maxHeight+1; i++){
                int listLength = nodes2.size(); //Holding variable
                for(int j = 0; j < listLength; j++){
                    String str = nodes2.get(j);
                    String subStr = str.substring(0, 1);
                    int a = Integer.valueOf(subStr);
                    if(a == i){
                        //First, all variables with the first character being the same number as the "max height"
                        searchNodes.add(str);
                    }
                }
                
                //Then this for-loop cuts off the tracking character from each element before placing it into
                //the return array.
                listLength = searchNodes.size();
                for(int j = 0; j < listLength; j++){
                    String str = searchNodes.get(j);
                    str = str.substring(1, str.length());
                    nodes.add(str);
                }

                searchNodes.clear();
                //clear the arraylist
            }

            //Removes any hanging "nils"
            while(nodes.get(nodes.size() - 1).equals("nil")){nodes.remove(nodes.size() - 1);}
            
            return nodes;
        }

        //This just prints a list of all the nodes.
        public void serialize(){
            ArrayList<String> nodes = makeList(root);
            System.out.println();
            for(String str : nodes){
                System.out.print(str + " ");
            }
        }

        //This returns the tree as a list to use as a variable.
        String serializeReturn(){
            ArrayList<String> nodes = makeList(root);
            String str = "";
            for(String s : nodes){
                str = str + s + " ";
            }
            return str;
        }

        public void deserialize(String str){
            if(str.length() == 0){
                System.out.println("No list");
                return;
            }
            String num = "";
            int start = 0; //Substringing start var
            int stop = 0; //Substringing end var
            for(int i = 0; i < str.length() - 1; i++){
                String subStr = str.substring(i, i + 1);
                if(checkChar(subStr)){ //Check for any non-number characters
                    if(start != stop){ //In the case there's a number between indexes "start" and "stop".
                        num = str.substring(start, stop);
                        int n = Integer.valueOf(num);
                        insert(n);
                    }
                    //In all cases of non-number characters found, move the "start" to where "stop" is.
                    start = stop + 1;
                }
                //Advance "stop" to the next character.
                stop++;
                
                if(start != stop){ //For any leftover numbers in the string.
                    num = str.substring(start, stop);
                    int n = Integer.valueOf(num);
                    insert(n);
                }
            }
            serialize(); //Print the recreated tree
        }

        boolean checkChar(String str){
            //Will check for these specific characters.
            if(str.equals(" ")){
                return true;
            }else if(str.equals("n")){
                return true;
            }else if(str.equals("i")){
                return true;
            }else if(str.equals("l")){
                return true;
            }else{
                return false;
            }
        }

        ArrayList<String> pOList(Node node, int height, int maxHeight){
            //This entire function is a pre-order traversal of the tree
            ArrayList<String> nodes = new ArrayList<String>();
            ArrayList<String> leftNodes = new ArrayList<String>();
            ArrayList<String> rightNodes = new ArrayList<String>();
            if(node == null){nodes.add(String.valueOf(height) + "nil");} //Nulls are included
            else{nodes.add(String.valueOf(height) + String.valueOf(node.key));}
            //By adding String.valueOf(height), I can keep track of which "generation" each node is a part of.
            //E.g. null --> "1null" or 2 --> "12".
            
            //There can obviously not be a full row of "null" children, so this is where the "maxheight" variable
            //becomes useful
            if(height + 1 <= maxHeight){
                //Even if node.left and node.right contain null nodes, these are exactly what I want to have.
                leftNodes = pOList(node.left, height + 1, maxHeight);
                rightNodes = pOList(node.right, height + 1, maxHeight);
                for(int i = 0; i < leftNodes.size(); i++){
                    //Each left and right node declare another generation of the tree.
                    nodes.add(leftNodes.get(i));
                    nodes.add(rightNodes.get(i));
                }
            }

            //Returns the arraylist of nodes
            return nodes;
        }



    }

