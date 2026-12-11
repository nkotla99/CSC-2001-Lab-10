public class HashTable<K, V> implements MyMap<K, V> {
  private HashNode<K, V>[] table;
  private int size;

  public HashTable(HashNode<K, V>[] table, int size) {
    this.table = table;
    this.size = size;
  }

  public static <K, V> HashTable<K, V> emptyHashTable() {
      return new HashTable<K, V>(new HashNode[5], 0);
  }

  @Override
  public V getItem(K key) {
    if(!this.contains(key)) throw new IllegalArgumentException();
    else {
      HashNode<K, V> curr = table[key.hashCode() % table.length];
      while(curr != null){
        if(curr.key().equals(key)) return curr.value();
        curr = curr.rest();
      }
    }
    return null;
  }

  @Override
  public void setItem(K key, V value) {
    int j = key.hashCode() % table.length;
    if(this.contains(key)) {
      this.removeItem(key);                                 // remove the original key from the list;
    } else {
      if((size + 1) > table.length){ // if load factor would be > 1, resize table & replace all values.
        HashNode<K,V>[] newTable = new HashNode[table.length*2];
        for(int i = 0; i < table.length; i++) {
          while(table[i] != null){
            int newIndex = (table[i].key()).hashCode() % newTable.length;
            newTable[newIndex] = new HashNode<K, V>(table[i].key(), table[i].value(), newTable[newIndex]);
            table[i] = table[i].rest();
          }
        }
        table = newTable;
      }
    }
    table[j] = new HashNode<K, V>(key, value, table[j]);  // add the new key-value pair to the front of the linkedlist.
    size++;
  }

  /** removes the key-value pair from the hash table and return the value.*/
  @Override
  public V removeItem(K key) {
    HashNode<K,V> newList = null;
    int i = key.hashCode() % table.length;
    V val = null;

    while(table[i] != null){
      if(!table[i].key().equals(key)){
        newList = new HashNode<K, V>(table[i].key(), table[i].value(), newList);
      } else {  // if we find the target key, then save the value, but don't add the pair to newList.
        val = table[i].value();
      }
      table[i] = table[i].rest();
    }
    table[i] = newList;

    // if we found & deleted the key-value pair, then value should not still be null
    if(val != null){
      size--;
      return val;
    } else throw new IllegalArgumentException();
  }

  /** return true if the key is present in the hash table, false if not **/
  @Override
  public boolean contains(K key) {
    int i = key.hashCode() % table.length;
    HashNode<K, V> curr = table[i];
    while(curr != null){
      if(curr.key().equals(key)) return true;
      curr = curr.rest();
    }
    return false;
  }

  @Override
  public int size() {
    return size;
  }

  @Override
  public HashNode<K, V> entries() {
    HashNode<K,V> chain = null;
    for(int i = 0; i < table.length; i++){
      if(table[i] != null){   // if the row is null skip it!!
        if(chain == null){    // if the chain is empty first of all, fill it with a non-empty row
          chain = table[i];
        } else {              // from there onwards, copy each value into the chain in the front.
          HashNode<K, V> curr = table[i];
          while(curr != null){
            chain = new HashNode(curr.key(), curr.value(), chain);
            curr = curr.rest();
          }
        }
      }
    }
    return chain;
  }
}
