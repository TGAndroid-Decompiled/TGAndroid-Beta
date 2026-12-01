package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class wxd extends gr4 implements j66 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final dj8 l0 = new dj8();

    @Override
    public final void A() {
        this.V = true;
        dj8 dj8Var = this.l0;
        dj8Var.a = (byte) 5;
        for (f66 f66Var : ((Map) dj8Var.b).values()) {
            f66Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        dj8 dj8Var = this.l0;
        dj8Var.a = (byte) 3;
        for (f66 f66Var : ((Map) dj8Var.b).values()) {
            f66Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        dj8 dj8Var = this.l0;
        dj8Var.a = (byte) 2;
        for (f66 f66Var : ((Map) dj8Var.b).values()) {
            f66Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        dj8 dj8Var = this.l0;
        dj8Var.a = (byte) 4;
        for (f66 f66Var : ((Map) dj8Var.b).values()) {
            f66Var.onStop();
        }
    }

    @Override
    public final void a(String str, f66 f66Var) {
        this.l0.a(str, f66Var);
    }

    @Override
    public final f66 b(Class cls, String str) {
        return (f66) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (f66 f66Var : ((Map) this.l0.b).values()) {
            f66Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (f66 f66Var : ((Map) this.l0.b).values()) {
            f66Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
