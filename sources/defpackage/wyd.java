package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class wyd extends as4 implements e76 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final vj8 l0 = new vj8();

    @Override
    public final void A() {
        this.V = true;
        vj8 vj8Var = this.l0;
        vj8Var.a = (byte) 5;
        for (a76 a76Var : ((Map) vj8Var.b).values()) {
            a76Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        vj8 vj8Var = this.l0;
        vj8Var.a = (byte) 3;
        for (a76 a76Var : ((Map) vj8Var.b).values()) {
            a76Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        vj8 vj8Var = this.l0;
        vj8Var.a = (byte) 2;
        for (a76 a76Var : ((Map) vj8Var.b).values()) {
            a76Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        vj8 vj8Var = this.l0;
        vj8Var.a = (byte) 4;
        for (a76 a76Var : ((Map) vj8Var.b).values()) {
            a76Var.onStop();
        }
    }

    @Override
    public final void a(String str, a76 a76Var) {
        this.l0.a(str, a76Var);
    }

    @Override
    public final a76 b(Class cls, String str) {
        return (a76) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (a76 a76Var : ((Map) this.l0.b).values()) {
            a76Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (a76 a76Var : ((Map) this.l0.b).values()) {
            a76Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
