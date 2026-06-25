import java.sql.Timestamp;
import java.util.*;

public class Restaurant {

    static Scanner sc = new Scanner(System.in);
    
    // Static instances of BST root and service for persistent state during program execution
    static BSTNode bstRoot = null;
    static FoodChainService service = new FoodChainService();

    // BST - Restaurant Management
    static class BSTNode {
        int data;
        BSTNode left, right;
        BSTNode(int data){ this.data=data; }
    }

    static BSTNode insertBST(BSTNode root,int data){
        if(root==null) return new BSTNode(data);
        if(data<root.data) root.left=insertBST(root.left,data);
        else root.right=insertBST(root.right,data);
        return root;
    }

    static void inorder(BSTNode root){
        if(root!=null){
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
        }
    }

    // BST Search
    static BSTNode searchBST(BSTNode root, int key) {
        if (root == null || root.data == key) return root;
        if (key < root.data) return searchBST(root.left, key);
        return searchBST(root.right, key);
    }

    // BST Delete
    static BSTNode deleteBST(BSTNode root, int key) {
        if (root == null) return null;
        if (key < root.data) {
            root.left = deleteBST(root.left, key);
        } else if (key > root.data) {
            root.right = deleteBST(root.right, key);
        } else {
            // Node with only one child or no child
            if (root.left == null) return root.right;
            else if (root.right == null) return root.left;
            
            // Node with two children
            root.data = minValue(root.right);
            root.right = deleteBST(root.right, root.data);
        }
        return root;
    }

    static int minValue(BSTNode root) {
        int minv = root.data;
        while (root.left != null) {
            minv = root.left.data;
            root = root.left;
        }
        return minv;
    }

    // AVL Tree - Order Management
    static class AVLNode{
        int data,height;
        AVLNode left,right;
        AVLNode(int data){ this.data=data; height=1; }
    }

    static int height(AVLNode n){ return n==null?0:n.height; }

    static int getBalance(AVLNode n){
        return n==null?0:height(n.left)-height(n.right);
    }

    static AVLNode rightRotate(AVLNode y){
        AVLNode x=y.left;
        AVLNode t=x.right;
        x.right=y;
        y.left=t;
        y.height=Math.max(height(y.left),height(y.right))+1;
        x.height=Math.max(height(x.left),height(x.right))+1;
        return x;
    }

    static AVLNode leftRotate(AVLNode x){
        AVLNode y=x.right;
        AVLNode t=y.left;
        y.left=x;
        x.right=t;
        x.height=Math.max(height(x.left),height(x.right))+1;
        y.height=Math.max(height(y.left),height(y.right))+1;
        return y;
    }

    static AVLNode insertAVL(AVLNode node,int key){
        if(node==null) return new AVLNode(key);
        if(key<node.data) node.left=insertAVL(node.left,key);
        else node.right=insertAVL(node.right,key);

        node.height=Math.max(height(node.left),height(node.right))+1;
        int balance=getBalance(node);

        if(balance>1 && key<node.left.data) return rightRotate(node);
        if(balance<-1 && key>node.right.data) return leftRotate(node);

        return node;
    }

    static void inorderAVL(AVLNode root){
        if(root!=null){
            inorderAVL(root.left);
            System.out.print(root.data+" ");
            inorderAVL(root.right);
        }
    }

    // BFS Graph
    static void bfsDemo(){
        System.out.println("Enter number of vertices:");
        int n=sc.nextInt();
        int a[][]=new int[n][n];

        System.out.println("Enter adjacency matrix:");
        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++)
                a[i][j]=sc.nextInt();

        System.out.println("Enter start vertex:");
        int start=sc.nextInt();

        boolean visited[]=new boolean[n];
        Queue<Integer> q=new LinkedList<>();
        visited[start]=true;
        q.add(start);

        System.out.print("BFS Traversal: ");
        while(!q.isEmpty()){
            int v=q.remove();
            System.out.print(v+" ");
            for(int i=0;i<n;i++){
                if(!visited[i] && a[v][i]!=0){
                    visited[i]=true;
                    q.add(i);
                }
            }
        }
        System.out.println();
    }

    // Dijkstra
    static void dijkstraDemo(){
        System.out.println("Enter no. of vertices");
        int n=sc.nextInt();
        int a[][]=new int[n][n];

        System.out.println("Enter edges matrix");
        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++)
                a[i][j]=sc.nextInt();

        int d[]=new int[n];
        boolean visited[]=new boolean[n];
        Arrays.fill(d,999);

        System.out.println("Enter starting vertex");
        int start=sc.nextInt();
        d[start]=0;

        for(int i=0;i<n;i++){
            int min=999,u=-1;
            for(int j=0;j<n;j++){
                if(!visited[j] && d[j]<min){
                    min=d[j];
                    u=j;
                }
            }
            if(u==-1) break;
            visited[u]=true;

            for(int j=0;j<n;j++){
                if(!visited[j] && a[u][j]!=0){
                    if(d[u]+a[u][j]<d[j])
                        d[j]=d[u]+a[u][j];
                }
            }
        }

        for(int i=0;i<n;i++)
            System.out.println(start+" -> "+i+" = "+d[i]);
    }

    // Quick Sort
    static void quickSort(int[] a,int left,int right){
        int pivot,i,j,temp;
        if(left<right){
            i=left; j=right; pivot=left;
            while(i<j){
                while(i<=right && a[i]<=a[pivot]) i++;
                while(a[j]>a[pivot]) j--;
                if(i<j){
                    temp=a[i]; a[i]=a[j]; a[j]=temp;
                }
            }
            temp=a[j]; a[j]=a[pivot]; a[pivot]=temp;
            quickSort(a,left,j-1);
            quickSort(a,j+1,right);
        }
    }

    // Segment Tree
    static int tree[];

    static void build(int arr[],int node,int start,int end){
        if(start==end) tree[node]=arr[start];
        else{
            int mid=(start+end)/2;
            build(arr,2*node,start,mid);
            build(arr,2*node+1,mid+1,end);
            tree[node]=tree[2*node]+tree[2*node+1];
        }
    }

    static int query(int node,int start,int end,int l,int r){
        if(r<start || l>end) return 0;
        if(l<=start && end<=r) return tree[node];
        int mid=(start+end)/2;
        return query(2*node,start,mid,l,r)+query(2*node+1,mid+1,end,l,r);
    }

    // Greedy Activity Selection
    static void greedyDemo(){
        int start[]={1,3,0,5,8,5};
        int finish[]={2,4,6,7,9,9};

        int count=1,lastFinish=finish[0];
        for(int i=1;i<start.length;i++){
            if(start[i]>=lastFinish){
                count++;
                lastFinish=finish[i];
            }
        }
        System.out.println("Maximum Deliveries Scheduled = "+count);
    }

    // LIS Dynamic Programming
    static void lisDemo(){
        int arr[]={100,120,90,140,150,180};
        int n=arr.length;
        int dp[]=new int[n];
        Arrays.fill(dp,1);
        int max=1;

        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                if(arr[i]>arr[j])
                    dp[i]=Math.max(dp[i],dp[j]+1);
            }
            max=Math.max(max,dp[i]);
        }
        System.out.println("Longest Increasing Order Trend Length = "+max);
    }

    // Sub-Menu for Order Management (Option 1)
    static void orderManagementMenu() {
        while(true){
            System.out.println("\n===== BST & POSTGRESQL ORDER MANAGEMENT =====");
            System.out.println("1. Place Order (Create)");
            System.out.println("2. Display Orders (Read)");
            System.out.println("3. Search Order (Search)");
            System.out.println("4. Update Order (Update)");
            System.out.println("5. Cancel Order (Delete)");
            System.out.println("6. Database Reports");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter choice: ");
            
            int ch = sc.nextInt();
            sc.nextLine(); // consume newline
            
            switch(ch){
                case 1: placeOrderFlow(); break;
                case 2: displayOrdersFlow(); break;
                case 3: searchOrderFlow(); break;
                case 4: updateOrderFlow(); break;
                case 5: cancelOrderFlow(); break;
                case 6: service.printReports(); break;
                case 7: return;
                default: System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // Place Order Flow (Create)
    static void placeOrderFlow() {
        System.out.println("\n--- Place New Order ---");
        System.out.print("Enter Order ID (Integer): ");
        int orderId = sc.nextInt();
        sc.nextLine(); // consume newline

        // Check if Order ID already exists in BST
        if (searchBST(bstRoot, orderId) != null) {
            System.out.println("Error: Order ID " + orderId + " already exists locally!");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();
        System.out.print("Enter Restaurant Name: ");
        String restaurantName = sc.nextLine();
        System.out.print("Enter Food Item Name: ");
        String foodName = sc.nextLine();
        System.out.print("Enter Category: ");
        String category = sc.nextLine();
        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        System.out.print("Enter Price per unit: ");
        double price = sc.nextDouble();
        sc.nextLine(); // consume newline
        System.out.print("Enter Delivery Partner Name: ");
        String deliveryPartner = sc.nextLine();
        System.out.print("Enter Source Location: ");
        String source = sc.nextLine();
        System.out.print("Enter Destination Location: ");
        String destination = sc.nextLine();
        System.out.print("Enter Delivery Status (Pending/Delivered): ");
        String deliveryStatus = sc.nextLine();
        System.out.print("Enter Rating (1.0 to 5.0): ");
        double rating = sc.nextDouble();
        sc.nextLine(); // consume newline

        double totalAmount = price * quantity;

        FoodChainRepository.OrderData newOrder = new FoodChainRepository.OrderData(
            orderId, customerName, restaurantName, foodName, category, quantity, price, totalAmount,
            deliveryPartner, source, destination, deliveryStatus, rating, new Timestamp(System.currentTimeMillis())
        );

        // 1. Insert into local BST
        bstRoot = insertBST(bstRoot, orderId);

        // 2. Synchronize with PostgreSQL database
        boolean dbSuccess = service.placeOrder(newOrder);

        // 3. Print status message
        if (dbSuccess) {
            System.out.println("Order Placed Successfully!");
        } else {
            System.out.println("Order inserted locally in BST, but failed to sync to Database.");
        }
    }

    // Display Orders Flow (Read)
    static void displayOrdersFlow() {
        System.out.println("\n--- Display Orders (From PostgreSQL) ---");
        List<FoodChainRepository.OrderData> list = service.getAllOrders();

        if (list.isEmpty()) {
            System.out.println("No records found in database.");
            return;
        }

        // Print header
        System.out.println("+---------+-----------------+----------------------+-----------------+-----+---------+------------+-----------------+-----------------+");
        System.out.println("| OrderId | Customer        | Restaurant           | Food Name       | Qty | Price   | Total      | Status          | Rating |");
        System.out.println("+---------+-----------------+----------------------+-----------------+-----+---------+------------+-----------------+-----------------+");

        for (FoodChainRepository.OrderData order : list) {
            System.out.printf("| %-7d | %-15s | %-20s | %-15s | %-3d | $%-6.2f | $%-9.2f | %-15s | %-6.1f |\n",
                order.orderId,
                truncate(order.customerName, 15),
                truncate(order.restaurantName, 20),
                truncate(order.foodName, 15),
                order.quantity,
                order.price,
                order.totalAmount,
                order.deliveryStatus,
                order.rating
            );
        }
        System.out.println("+---------+-----------------+----------------------+-----------------+-----+---------+------------+-----------------+-----------------+");
    }

    // Search Order Flow (Search)
    static void searchOrderFlow() {
        System.out.print("\nEnter Order ID to search: ");
        int orderId = sc.nextInt();
        sc.nextLine(); // consume newline

        // 1. Search locally using BST
        System.out.println("Searching local BST...");
        BSTNode node = searchBST(bstRoot, orderId);
        if (node != null) {
            System.out.println("Result: Order ID " + orderId + " found in BST.");
        } else {
            System.out.println("Result: Order ID " + orderId + " not found in local BST.");
        }

        // 2. Fetch from PostgreSQL Database
        System.out.println("Searching PostgreSQL Database...");
        FoodChainRepository.OrderData dbOrder = service.getOrderById(orderId);

        if (dbOrder != null) {
            System.out.println("\n--- Order Details Found ---");
            System.out.println("Order ID          : " + dbOrder.orderId);
            System.out.println("Customer Name     : " + dbOrder.customerName);
            System.out.println("Restaurant Name   : " + dbOrder.restaurantName);
            System.out.println("Food Item Name    : " + dbOrder.foodName);
            System.out.println("Category          : " + dbOrder.category);
            System.out.println("Quantity          : " + dbOrder.quantity);
            System.out.println("Price per unit    : $" + dbOrder.price);
            System.out.println("Total Amount      : $" + dbOrder.totalAmount);
            System.out.println("Delivery Partner  : " + dbOrder.deliveryPartner);
            System.out.println("Source Location   : " + dbOrder.source);
            System.out.println("Destination Loc   : " + dbOrder.destination);
            System.out.println("Delivery Status   : " + dbOrder.deliveryStatus);
            System.out.println("Rating            : " + dbOrder.rating + " / 5.0");
            System.out.println("Order Timestamp   : " + dbOrder.orderDate);
        } else {
            System.out.println("Result: Order details not found in PostgreSQL Database.");
        }
    }

    // Update Order Flow (Update)
    static void updateOrderFlow() {
        System.out.print("\nEnter Order ID to update: ");
        int orderId = sc.nextInt();
        sc.nextLine(); // consume newline

        // Check if exists in DB
        FoodChainRepository.OrderData existing = service.getOrderById(orderId);
        if (existing == null) {
            System.out.println("Order ID " + orderId + " not found in database.");
            return;
        }

        System.out.println("Order found! Enter new values (or press enter to keep current):");
        
        System.out.print("Customer Name [" + existing.customerName + "]: ");
        String name = sc.nextLine();
        if(!name.trim().isEmpty()) existing.customerName = name;

        System.out.print("Restaurant Name [" + existing.restaurantName + "]: ");
        String rest = sc.nextLine();
        if(!rest.trim().isEmpty()) existing.restaurantName = rest;

        System.out.print("Food Item Name [" + existing.foodName + "]: ");
        String food = sc.nextLine();
        if(!food.trim().isEmpty()) existing.foodName = food;

        System.out.print("Category [" + existing.category + "]: ");
        String cat = sc.nextLine();
        if(!cat.trim().isEmpty()) existing.category = cat;

        System.out.print("Quantity [" + existing.quantity + "]: ");
        String qtyStr = sc.nextLine();
        if(!qtyStr.trim().isEmpty()) {
            existing.quantity = Integer.parseInt(qtyStr);
        }

        System.out.print("Price per unit [" + existing.price + "]: ");
        String priceStr = sc.nextLine();
        if(!priceStr.trim().isEmpty()) {
            existing.price = Double.parseDouble(priceStr);
        }
        existing.totalAmount = existing.price * existing.quantity;

        System.out.print("Delivery Partner [" + existing.deliveryPartner + "]: ");
        String dp = sc.nextLine();
        if(!dp.trim().isEmpty()) existing.deliveryPartner = dp;

        System.out.print("Source [" + existing.source + "]: ");
        String srcLoc = sc.nextLine();
        if(!srcLoc.trim().isEmpty()) existing.source = srcLoc;

        System.out.print("Destination [" + existing.destination + "]: ");
        String destLoc = sc.nextLine();
        if(!destLoc.trim().isEmpty()) existing.destination = destLoc;

        System.out.print("Delivery Status [" + existing.deliveryStatus + "]: ");
        String status = sc.nextLine();
        if(!status.trim().isEmpty()) existing.deliveryStatus = status;

        System.out.print("Rating [" + existing.rating + "]: ");
        String ratingStr = sc.nextLine();
        if(!ratingStr.trim().isEmpty()) {
            existing.rating = Double.parseDouble(ratingStr);
        }

        // Make sure it is in local BST
        if (searchBST(bstRoot, orderId) == null) {
            bstRoot = insertBST(bstRoot, orderId);
        }

        // Sync to Database
        boolean dbSuccess = service.updateOrder(existing);
        if (dbSuccess) {
            System.out.println("Order Updated Successfully!");
        } else {
            System.out.println("Failed to update database record.");
        }
    }

    // Cancel Order Flow (Delete)
    static void cancelOrderFlow() {
        System.out.print("\nEnter Order ID to cancel/delete: ");
        int orderId = sc.nextInt();
        sc.nextLine(); // consume newline

        // 1. Delete from local BST
        bstRoot = deleteBST(bstRoot, orderId);
        System.out.println("Order ID " + orderId + " deleted from local BST.");

        // 2. Delete from PostgreSQL Database
        boolean dbSuccess = service.cancelOrder(orderId);

        // 3. Display success message
        if (dbSuccess) {
            System.out.println("Order Cancelled/Deleted Successfully!");
        } else {
            System.out.println("BST deletion complete, but failed to delete from PostgreSQL.");
        }
    }

    // Truncates string helper for nice tabular representation
    private static String truncate(String str, int len) {
        if (str == null) return "";
        if (str.length() <= len) return str;
        return str.substring(0, len - 3) + "...";
    }

    public static void main(String[] args){
        while(true){
            System.out.println("\n===== FOODCHAIN PROJECT =====");
            System.out.println("1. BST - Restaurant & Order Management");
            System.out.println("2. AVL Tree - Order Management");
            System.out.println("3. BFS - Delivery Partner Search");
            System.out.println("4. Dijkstra - Fastest Route");
            System.out.println("5. Quick Sort - Restaurant Ranking");
            System.out.println("6. Segment Tree - Order Analytics");
            System.out.println("7. Greedy - Delivery Scheduling");
            System.out.println("8. Dynamic Programming - Growth Analysis");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            int ch=sc.nextInt();

            switch(ch){
                case 1:
                    orderManagementMenu();
                    break;
                case 2:
                    AVLNode avlRoot=null;
                    System.out.println("Enter number of orders:");
                    int m=sc.nextInt();
                    for(int i=0;i<m;i++) avlRoot=insertAVL(avlRoot,sc.nextInt());
                    inorderAVL(avlRoot); System.out.println();
                    break;
                case 3: bfsDemo(); break;
                case 4: dijkstraDemo(); break;
                case 5:
                    System.out.println("Enter number of ratings:");
                    int size=sc.nextInt();
                    int arr[]=new int[size];
                    for(int i=0;i<size;i++) arr[i]=sc.nextInt();
                    quickSort(arr,0,size-1);
                    for(int x:arr) System.out.print(x+" ");
                    System.out.println();
                    break;
                case 6:
                    System.out.println("Enter number of order records:");
                    int len=sc.nextInt();
                    int orders[]=new int[len];
                    for(int i=0;i<len;i++) orders[i]=sc.nextInt();
                    tree=new int[4*len];
                    build(orders,1,0,len-1);
                    System.out.println("Enter query range (l r):");
                    int l=sc.nextInt();
                    int r=sc.nextInt();
                    System.out.println("Total Orders = "+query(1,0,len-1,l,r));
                    break;
                case 7: greedyDemo(); break;
                case 8: lisDemo(); break;
                case 9: System.exit(0);
            }
        }
    }
}
