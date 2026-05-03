class DynamicArray {

    int[] internal_arr;
    int capacity;
    int size;

    public DynamicArray(int capacity) {
        this.internal_arr = new int[capacity];
        this.capacity = capacity;
        this.size = 0;
    }

    public int get(int i) {
        return internal_arr[i];
    }

    public void set(int i, int n) {
        this.internal_arr[i] = n;
        // if (this.size + 1 > this.capacity) {
        //     this.resize();
        // }
        // // if i == size = push directly, it's the last element
        // if (i == this.size && i < this.capacity) {
        //     this.internal_arr[i] = n;
        //     this.size += 1;
        //     return;
        // } else if (i < this.size && i < this.capacity) {
        //     // trying to push somewhere in the middle
        //     int candidate = n;
        //     for(int t=i; t<this.size; t++) {
        //         int temp = this.internal_arr[t];
        //         this.internal_arr[t] = candidate;
        //         candidate = temp;

        //         if (t == size -1) {
        //             this.internal_arr[size-1] = candidate;
        //         }
        //     }
        //     // increase the size after this

        // } else if (i > this.size && i < this.capacity) {
        //     // trying to insert somewhere after size,
        //     // this better a be pushback() call
        //     this.pushback(n);

        // } else {
        //     // this is an impossible condition
        //     throw new RuntimeException("impossible condition");
        // }
    }

    public void pushback(int n) {
        if (this.capacity == this.size) {
            // resize here
            this.resize();
            // System.out.println("arrray resized..");
        }

        this.internal_arr[this.size] = n;
        this.size += 1;
    }

    public int popback() {
        if (this.size == 0) return 0;
        int returnItem = this.internal_arr[this.size-1];
        this.internal_arr[this.size-1] = 0;
        this.size -= 1;
        return returnItem;
    }

    private void resize() {
        int[] newInternalArr = new int[this.capacity*2];
        for(int i=0; i < this.internal_arr.length; i++) {
            newInternalArr[i] = this.internal_arr[i];
        }
        this.internal_arr = newInternalArr;
        this.capacity *= 2;
    }

    public int getSize() {
        return this.size;
    }

    public int getCapacity() {
        return this.capacity;
    }
}
