package defpackage;
public abstract class wwc extends vwc {
    public ah8[] a;
    public String b;
    public int c;

    public wwc(wwc wwcVar) {
        this.a = null;
        this.c = 0;
        this.b = wwcVar.b;
        this.a = qhf.e(wwcVar.a);
    }

    public ah8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(ah8[] ah8VarArr) {
        if (!qhf.a(this.a, ah8VarArr)) {
            this.a = qhf.e(ah8VarArr);
            return;
        }
        ah8[] ah8VarArr2 = this.a;
        for (int i = 0; i < ah8VarArr.length; i++) {
            ah8VarArr2[i].a = ah8VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = ah8VarArr[i].b;
                if (i2 < fArr.length) {
                    ah8VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public wwc() {
        this.a = null;
        this.c = 0;
    }
}
