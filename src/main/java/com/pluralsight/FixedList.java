package com.pluralsight;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class FixedList<T>{
  private List<T> items = new ArrayList<>();
  private int size;
  private int maxSize;
  public FixedList(int maxSize) {
    this.maxSize = maxSize;
    this.size = 0;
  }

  public boolean add(T item){
      if(size >= maxSize){
          return false;
      }
      items.add(item);
      size++;
      return true;
  }

  public List<T> getItems(){
      return items;
  }
}
