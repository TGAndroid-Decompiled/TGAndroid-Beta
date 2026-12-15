package defpackage;
public abstract class xnc extends wnc {
    public ha8[] a;
    public String b;
    public int c;

    public xnc(xnc xncVar) {
        this.a = null;
        this.c = 0;
        this.b = xncVar.b;
        this.a = x6f.e(xncVar.a);
    }

    public ha8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(ha8[] ha8VarArr) {
        if (!x6f.a(this.a, ha8VarArr)) {
            this.a = x6f.e(ha8VarArr);
            return;
        }
        ha8[] ha8VarArr2 = this.a;
        for (int i = 0; i < ha8VarArr.length; i++) {
            ha8VarArr2[i].a = ha8VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = ha8VarArr[i].b;
                if (i2 < fArr.length) {
                    ha8VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public xnc() {
        this.a = null;
        this.c = 0;
    }
}
