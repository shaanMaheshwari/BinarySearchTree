package implementation;

import java.util.Comparator;
import java.util.TreeSet;

public class BinarySearchTree<K, V> {
	/*
	 * You may not modify the Node class and may not add any instance nor static
	 * variables to the BinarySearchTree class.
	 */
	private class Node {
		private K key;
		private V value;
		private Node left, right;

		private Node(K key, V value) {
			this.key = key;
			this.value = value;
		}
	}

	private Node root;
	private int treeSize, maxEntries;
	private Comparator<K> comparator;

	public BinarySearchTree(Comparator<K> comparator, int maxEntries) {
		if(comparator == null || maxEntries < 1) {
			throw new IllegalArgumentException("Invalid Parameter.");
		}
		
		root = null;
		treeSize = 0;
		this.comparator = comparator;
		this.maxEntries = maxEntries;
		
	}

	
	public BinarySearchTree<K, V> add(K key, V value) throws TreeIsFullException {
		if(isFull()) {
			throw new TreeIsFullException("Tree is full.");
		}
		
		addAux(root, key, value);
		
		return this;
	}
	
	
	private void addAux(Node curr, K key, V value) {
		if(isEmpty()) {
			root = new Node(key, value);
			treeSize++;	
			return;
		}
		
		int comp = comparator.compare(curr.key, key);
		
		if(comp > 0) {
			if(curr.left == null) {
				curr.left = new Node(key, value);
				treeSize++;
				return;
			} else {
				addAux(curr.left, key, value);
			}
		} else if (comp < 0) {
			if(curr.right == null) {
				curr.right = new Node(key, value);
				treeSize++;
				return;
			} else {
				addAux(curr.right, key, value);
			}
		} else {
			curr.value = value;
		}
		
	}

	
	public String toString() {
		if(isEmpty()) {
			return "EMPTY TREE";
		}
		return toStringAux(root);
	}
	
	
	private String toStringAux(Node curr) {
		if(curr == null) {
			return "";
		}
		
		StringBuilder s = new StringBuilder("");
		
		s.append(toStringAux(curr.left));
		
		//print current
		s.append("{" + curr.key + ":" + curr.value + "}");
		
		//traverse right
		s.append(toStringAux(curr.right));
		
		
		return s.toString();
	}
	
	
	

	/* Provided: */
	public boolean isEmpty() {
		return root == null;
	}

	/* Provided: */
	public int size() {
		return treeSize;
	}

	/* Provided: */
	public boolean isFull() {
		return treeSize == maxEntries;
	}

	
	public KeyValuePair<K, V> getMinimumKeyValue() throws TreeIsEmptyException {
		if(isEmpty()) {
			throw new TreeIsEmptyException("EMPTY TREE");
		}
		
		return getMinimumKeyValueAux(root);
	}
	
	
	private KeyValuePair<K, V> getMinimumKeyValueAux(Node curr) {
		if(curr.left == null) {
			return new KeyValuePair<K, V>(curr.key, curr.value);
		} else {
			return getMinimumKeyValueAux(curr.left);
		}
	}

	
	public KeyValuePair<K, V> getMaximumKeyValue() throws TreeIsEmptyException {
		if(isEmpty()) {
			throw new TreeIsEmptyException("EMPTY TREE");
		}
		
		return getMaximumKeyValueAux(root);
	}
	
	
	private KeyValuePair<K, V> getMaximumKeyValueAux(Node curr) {
		if(curr.right == null) {
			return new KeyValuePair<K, V>(curr.key, curr.value);
		} else {
			return getMaximumKeyValueAux(curr.right);
		}
	}

	
	public KeyValuePair<K, V> find(K key) {
		return findAux(key, root);
	}
	
	
	private KeyValuePair<K, V> findAux(K key, Node curr) {
		if(curr == null) {
			return null;
		} else {
			if(comparator.compare(curr.key, key) < 0) {
				return findAux(key, curr.right);
			} else if (comparator.compare(curr.key, key) > 0) {
				return findAux(key, curr.left);
			} else {
				return new KeyValuePair<K, V>(curr.key, curr.value);
			}
		}
	}

	
	public BinarySearchTree<K, V> delete(K key) throws TreeIsEmptyException {
		if(key == null) {
			throw new IllegalArgumentException("Key is null.");
		}
		
		if(isEmpty()) {
			throw new TreeIsEmptyException("EMPTY TREE");
		}
		
		root = deleteAux(key, root);
		
		
		return this;
	}
	
	
	private Node deleteAux(K key, Node curr) throws TreeIsEmptyException{
		if(curr == null) {
			return null;
		} else {
			if(comparator.compare(curr.key, key) < 0) {
				curr.right = deleteAux(key, curr.right);
			} else if (comparator.compare(curr.key, key) > 0) {
				curr.left = deleteAux(key, curr.left);
			} else {
				if(curr.left != null && curr.right == null) {
					treeSize--;
					return null;
				} else if (curr.left == null && curr.right != null) {
					treeSize--;
					return null;
				} else if (curr.left == null && curr.right == null){
					treeSize--;
					return null;
				} else {
					
					KeyValuePair<K, V> max = getMaximumKeyValueAux(curr.left);
					
					curr.left = deleteAux(max.getKey(), curr.left);

					curr.key = max.getKey();
					curr.value = max.getValue();
					
					
					
				}
				
			}
			return curr;
		}
	}

	public void processInorder(Callback<K, V> callback) {
		if(callback == null) {
			throw new IllegalArgumentException("Null Parameter.");
		}
		
		processAux(callback, root);
	}
	
	
	private void processAux(Callback<K, V> callback, Node curr) {
		if(curr == null) {
			return;
		} else {
			processAux(callback, curr.left);
			callback.process(curr.key, curr.value);
			processAux(callback, curr.right);
			return;
		}
	}

	public BinarySearchTree<K, V> subTree(K lowerLimit, K upperLimit) {
		if(lowerLimit == null || upperLimit == null || comparator.compare(lowerLimit, upperLimit) > 0) {
			throw new IllegalArgumentException("Invalid Parameters");
		}
		
		BinarySearchTree<K, V> sub = new BinarySearchTree<K, V>(comparator, maxEntries);
		subAux(lowerLimit, upperLimit, sub, root);
		return sub;
	}
	
	
	private void subAux(K lowerLimit, K upperLimit, BinarySearchTree<K, V> sub, Node curr) {
		if (curr == null) {
			return;
		} else {
			int lowerComp = comparator.compare(lowerLimit, curr.key);
			int upperComp = comparator.compare(upperLimit, curr.key);
			
			if(lowerComp <= 0 && upperComp >= 0) {
				try {
					sub.add(curr.key, curr.value);
				} catch (TreeIsFullException e) {
					e.printStackTrace();
				}
				subAux(lowerLimit, upperLimit, sub, curr.left);
				subAux(lowerLimit, upperLimit, sub, curr.right);
			} else if (lowerComp > 0) {
				subAux(lowerLimit, upperLimit, sub, curr.right);
			} else if (upperComp < 0) {
				subAux(lowerLimit, upperLimit, sub, curr.left);
			}
		}
	}

	
	public TreeSet<V> getLeavesValues() {
		TreeSet<V> tree = new TreeSet<V>();
		leaveAux(tree, root);
		
		return tree;
	}
	
	
	private void leaveAux(TreeSet<V> tree, Node curr) {
		if(curr == null) {
			return;
		} else if (curr.left == null && curr.right == null) {
			tree.add(curr.value);
		} else {
			leaveAux(tree, curr.left);
			leaveAux(tree, curr.right);
			return;
		}
	}
}
