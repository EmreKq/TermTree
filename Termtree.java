public class Termtree
{
    private BinaryTree<String> term;
    
    public Termtree(){
        BinaryTree b1 = new BinaryTree("7");
        BinaryTree b2 = new BinaryTree("9");
        BinaryTree b3 = new BinaryTree("4");
        BinaryTree b4 = new BinaryTree("/",b1,b2);
        BinaryTree b5 = new BinaryTree("3");
        BinaryTree b6 = new BinaryTree("+",b3,b4);
        BinaryTree b7 = new BinaryTree("5");
        BinaryTree b8 = new BinaryTree("6");
        BinaryTree b9 = new BinaryTree("*",b5,b6);
        BinaryTree b10 = new BinaryTree("3");
        BinaryTree b11 = new BinaryTree("*",b7,b8);
        BinaryTree b12 = new BinaryTree("8");
        BinaryTree b13 = new BinaryTree("-",b9,b10);
        BinaryTree b14 = new BinaryTree("-",b11,b12);
        term = new BinaryTree("+",b13,b14);
    }
    
    public String preOrder(){
        return preOrderRek(term);
    }
    
    public String preOrderRek(BinaryTree<String> tree){
        if(tree.isEmpty()){
            return "";
        }
        else{
            return tree.getContent() + preOrderRek(tree.getLeftTree()) + preOrderRek(tree.getRightTree());
        }
    }
    
    public String InOrder(){
        return InOrderRek(term);
    }
    
    public String InOrderRek(BinaryTree<String> tree){
        if(tree.isEmpty()){
            return "";
        }
        else{
            return InOrderRek(tree.getLeftTree()) + tree.getContent() + InOrderRek(tree.getRightTree());
        }
    }
    
    public String PostOrder(){
        return PostOrderRek(term);
    }
    
    public String PostOrderRek(BinaryTree<String> tree){
        if(tree.isEmpty()){
            return "";
        }
        else{
            return PostOrderRek(tree.getLeftTree()) + PostOrderRek(tree.getRightTree()) + tree.getContent();
        }
    }
    
    public double Berechne(){
        return PreBerechnen(term);
    }
    
    public double PreBerechnen(BinaryTree<String> tree){
        if(tree.getContent().equals("+")){
            return PreBerechnen(tree.getLeftTree()) + PreBerechnen(tree.getRightTree());
        }
        else if(tree.getContent().equals("-")){
            return PreBerechnen(tree.getLeftTree()) - PreBerechnen(tree.getRightTree());
        }
        else if(tree.getContent().equals("*")){
            return PreBerechnen(tree.getLeftTree()) * PreBerechnen(tree.getRightTree());
        }
        else if(tree.getContent().equals("/")){
            return PreBerechnen(tree.getLeftTree()) / PreBerechnen(tree.getRightTree());
        }
        else{
            return Double.valueOf(tree.getContent());
        }
    }
}
