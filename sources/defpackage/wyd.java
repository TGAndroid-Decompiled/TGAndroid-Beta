package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class wyd extends yr4 implements c76 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final uj8 l0 = new uj8();

    @Override
    public final void A() {
        this.V = true;
        uj8 uj8Var = this.l0;
        uj8Var.a = (byte) 5;
        for (y66 y66Var : ((Map) uj8Var.b).values()) {
            y66Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        uj8 uj8Var = this.l0;
        uj8Var.a = (byte) 3;
        for (y66 y66Var : ((Map) uj8Var.b).values()) {
            y66Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        uj8 uj8Var = this.l0;
        uj8Var.a = (byte) 2;
        for (y66 y66Var : ((Map) uj8Var.b).values()) {
            y66Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        uj8 uj8Var = this.l0;
        uj8Var.a = (byte) 4;
        for (y66 y66Var : ((Map) uj8Var.b).values()) {
            y66Var.onStop();
        }
    }

    @Override
    public final void a(String str, y66 y66Var) {
        this.l0.a(str, y66Var);
    }

    @Override
    public final y66 b(Class cls, String str) {
        return (y66) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (y66 y66Var : ((Map) this.l0.b).values()) {
            y66Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (y66 y66Var : ((Map) this.l0.b).values()) {
            y66Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
