public class Point3D extends Point2D {
    private float z = 0.0f;
    public Point3D() {
    }
    public Point3D(float x,float y,float z) {
        super(x,y);
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public float getZ() {
        return this.z;
    }

    public void setZ(float z) {
        this.z = z;
    }
    public void setXYZ(float x,float y,float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    public float[] getXYZ () {
        float[] mang = new float[3];
        mang[0] = this.x;
        mang[1] = this.y;
        mang[2] = this.z;
        return mang;
    }

    @Override
    public String toString() {
        return "Point3D{" +
                "z=" + z +
                ", x=" + x +
                ", y=" + y +
                '}';
    }
}
