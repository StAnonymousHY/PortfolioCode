package tree;

import java.util.Collection;

/**
 * This class represents a non-empty search tree. An instance of this class
 * should contain:
 * <ul>
 * <li>A key
 * <li>A value (that the key maps to)
 * <li>A reference to a left Tree that contains key:value pairs such that the
 * keys in the left Tree are less than the key stored in this tree node.
 * <li>A reference to a right Tree that contains key:value pairs such that the
 * keys in the right Tree are greater than the key stored in this tree node.
 * </ul>
 * 
 */
public class NonEmptyTree<K extends Comparable<K>, V> implements Tree<K, V> {

	/* Provide whatever instance variables you need */

	private K key;
	private V value;
	private Tree<K, V> left, right;

	/**
	 * Only constructor we need.
	 * 
	 * @param key
	 * @param value
	 * @param left
	 * @param right
	 */
	public NonEmptyTree(K key, V value, Tree<K, V> left, Tree<K, V> right) {
		this.key = key;
		this.value = value;
		this.left = left;
		this.right = right;
	}

	public V search(K key) {
		if (key.compareTo(this.key) == 0)
			return this.value;
		if (this.key.compareTo(key) < 0)
			return right.search(key);
		return left.search(key);
	}

	public NonEmptyTree<K, V> insert(K key, V value) {
		if (this.key == null)
			return this;
		if (this.key.compareTo(key) == 0) {
			this.value = value;
			return this;
		}
		if (this.key.compareTo(key) < 0) {
			this.right = this.right.insert(key, value);
			return this;
		}
		if(this.key.compareTo(key) > 0)
		{
			this.left = this.left.insert(key, value);
			return this;
		}
		return this;
	}

	public Tree<K, V> delete(K key) {
		if (this.key.compareTo(key) == 0) {
			try {
				K max = left.max();
				deleteAux(key,max);
			} catch (TreeIsEmptyException e) {
				try {
					K minimum = right.min();
					this.key = minimum;
					value = right.search(minimum);
					right = right.delete(minimum);
				} catch (TreeIsEmptyException e1) {
					return EmptyTree.getInstance();
				}
			}
		}

		try {
			if (this.key.compareTo(key) < 0) {
				this.right = right.delete(key);
			} else if (this.key.compareTo(key) > 0) {
				this.left = left.delete(key);
			}
		} finally {
			return this;
		}
	}

	public K max() {
		K result = key;
		try {
			result = right.max();
		} catch (TreeIsEmptyException e) {
			return result;
		}
		return result;
	}

	public K min() {
		K result = key;
		try {
			result = left.min();
		} catch (TreeIsEmptyException e) {
			return result;
		}
		return result;
	}

	public int size() {
		return 1 + left.size() + right.size();
	}

	public void addKeysToCollection(Collection<K> c) {
		if (c != null) {
			c.add(key);
			this.left.addKeysToCollection(c);
			this.right.addKeysToCollection(c);
		}
	}

	public Tree<K, V> subTree(K fromKey, K toKey) {
		Tree<K, V> ans = null;

		if (this.key.compareTo(fromKey) < 0) {
			ans = this.right.subTree(fromKey, toKey);
			return ans;
		} else if (this.key.compareTo(toKey) > 0) {
			ans = this.left.subTree(fromKey, toKey);
			return ans;
		} else {
			return new NonEmptyTree<K, V>(this.key, this.value, left.subTree(fromKey, toKey), right.subTree(fromKey, toKey));
		}
	}

	public int height() {
		int LH = left.height();
		int RH = right.height();
		if(LH>RH)
			return 1+LH;
		return 1+RH;
	}

	public void inorderTraversal(TraversalTask<K, V> p) {
		if (p != null) {
			left.inorderTraversal(p);
			p.performTask(key, value);
			right.inorderTraversal(p);
		}
	}

	public void rightRootLeftTraversal(TraversalTask<K, V> p) {
		if (p != null) {
			right.rightRootLeftTraversal(p);
			p.performTask(key, value);
			left.rightRootLeftTraversal(p);
		}
	}
	
	public void deleteAux(K key, K max) {
		this.key = max;
		value = left.search(max);
		left = left.delete(max);
	}
}