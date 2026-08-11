/*  This class uses Object[] arrays.
*   To add multiple objects at once, make sure those are inside an
*     Object[] array.
*/

public class Queue {
    Object[] values;

    public Queue() {
        this.values = new Object[0];
    }

    public Queue(Object[] array) {
        this.values = array.clone();
    }

    public void enqueue(Object value) {
        Object[] newValues = new Object[this.values.length+1];
        for (int x=0;x<this.values.length;x++) {
            newValues[x] = this.values[x];
        }
        newValues[this.values.length] = value;
        this.values = newValues;
    }

    public void enqueue(Object[] array){
        Object[] newValues = new Object[this.values.length+array.length];
        for (int x=0;x<this.values.length;x++) {
            newValues[x] = this.values[x];
        }
        for (int x=this.values.length; x<newValues.length; x++) {
            newValues[x] = array[x - this.values.length];
        }
        this.values = newValues;
    }

    public Object peek() {
        if (this.values.length==0){
            return null;
        }
        return this.values[0];
    }

    public Object dequeue() {
        Object[] newValues = new Object[this.values.length - 1];
        for (int x=0; x<newValues.length; x++) {
            newValues[x] = this.values[x+1];
        }
        Object value = this.peek();
        this.values = newValues;
        return value;
    }

    public boolean isEmpty() {
        return this.values.length==0;
    }
}