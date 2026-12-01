package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class xxd extends fr4 implements i66 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final fj8 l0 = new fj8();

    @Override
    public final void A() {
        this.V = true;
        fj8 fj8Var = this.l0;
        fj8Var.a = (byte) 5;
        for (e66 e66Var : ((Map) fj8Var.b).values()) {
            e66Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        fj8 fj8Var = this.l0;
        fj8Var.a = (byte) 3;
        for (e66 e66Var : ((Map) fj8Var.b).values()) {
            e66Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        fj8 fj8Var = this.l0;
        fj8Var.a = (byte) 2;
        for (e66 e66Var : ((Map) fj8Var.b).values()) {
            e66Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        fj8 fj8Var = this.l0;
        fj8Var.a = (byte) 4;
        for (e66 e66Var : ((Map) fj8Var.b).values()) {
            e66Var.onStop();
        }
    }

    @Override
    public final void a(String str, e66 e66Var) {
        this.l0.a(str, e66Var);
    }

    @Override
    public final e66 b(Class cls, String str) {
        return (e66) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (e66 e66Var : ((Map) this.l0.b).values()) {
            e66Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (e66 e66Var : ((Map) this.l0.b).values()) {
            e66Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
