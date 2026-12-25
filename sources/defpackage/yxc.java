package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class yxc extends zxc {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    public yxc(yxc yxcVar, ru ruVar) {
        ayc aycVar;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = yxcVar.c;
        this.d = yxcVar.d;
        this.e = yxcVar.e;
        this.f = yxcVar.f;
        this.g = yxcVar.g;
        this.h = yxcVar.h;
        this.i = yxcVar.i;
        String str = yxcVar.k;
        this.k = str;
        if (str != null) {
            ruVar.put(str, this);
        }
        matrix.set(yxcVar.j);
        ArrayList arrayList = yxcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof yxc) {
                this.b.add(new yxc((yxc) obj, ruVar));
            } else {
                if (obj instanceof xxc) {
                    xxc xxcVar = (xxc) obj;
                    ?? aycVar2 = new ayc(xxcVar);
                    aycVar2.e = 0.0f;
                    aycVar2.g = 1.0f;
                    aycVar2.h = 1.0f;
                    aycVar2.i = 0.0f;
                    aycVar2.j = 1.0f;
                    aycVar2.k = 0.0f;
                    aycVar2.l = Paint.Cap.BUTT;
                    aycVar2.m = Paint.Join.MITER;
                    aycVar2.n = 4.0f;
                    aycVar2.d = xxcVar.d;
                    aycVar2.e = xxcVar.e;
                    aycVar2.g = xxcVar.g;
                    aycVar2.f = xxcVar.f;
                    aycVar2.c = xxcVar.c;
                    aycVar2.h = xxcVar.h;
                    aycVar2.i = xxcVar.i;
                    aycVar2.j = xxcVar.j;
                    aycVar2.k = xxcVar.k;
                    aycVar2.l = xxcVar.l;
                    aycVar2.m = xxcVar.m;
                    aycVar2.n = xxcVar.n;
                    aycVar = aycVar2;
                } else if (obj instanceof wxc) {
                    aycVar = new ayc((wxc) obj);
                } else {
                    qac.g("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(aycVar);
                Object obj2 = aycVar.b;
                if (obj2 != null) {
                    ruVar.put(obj2, aycVar);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((zxc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                z |= ((zxc) arrayList.get(i)).b(iArr);
                i++;
            } else {
                return z;
            }
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public yxc() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }
}
