/*  This class uses Object[] arrays.
 *   To add multiple objects at once, make sure those are inside an
 *     Object[] array.
 */


public class Stack {
    Object[] values;

    public Stack() {
        this.values = new Object[0];
    }

    public Stack(Object[] array) {
        this.values = array.clone();
    }

    public void add(Object value) {
        Object[] newValues = new Object[this.values.length+1];
        for (int x=0;x<this.values.length;x++) {
            newValues[x] = this.values[x];
        }
        newValues[this.values.length] = value;
        this.values = newValues;
    }

    public void add(Object[] array){
        Object[] newValues = new Object[this.values.length+array.length];
        for (int x=0;x<this.values.length;x++) {
            newValues[x] = this.values[x];
        }
        for (int x=this.values.length; x<newValues.length; x++) {
            newValues[x] = array[x];
        }
        this.values = newValues;
    }

    public Object peek() {
        if (this.values.length==0){
            return null;
        }
        return this.values[this.values.length-1];
    }

    public Object pop() {
        Object[] newValues = new Object[this.values.length - 1];
        for (int x=0; x<newValues.length; x++) {
            newValues[x] = this.values[x];
        }
        Object value = this.peek();
        this.values = newValues;
        return value;
    }

    public boolean isEmpty() {
        return this.values.length==0;
    }
}