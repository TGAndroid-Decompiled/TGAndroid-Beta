package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class xc8 implements ne8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final ad8 d;

    public xc8(ad8 ad8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = ad8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final void S() {
        byte b = this.a;
    }

    @Override
    public final void d0(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        ad8 ad8Var = this.d;
        switch (b) {
            case 0:
                ad8Var.removeSelfFromStack();
                if (!z) {
                    ad8Var.f0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                ad8Var.removeSelfFromStack();
                if (!z) {
                    ad8Var.f0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void w() {
        byte b = this.a;
    }

    @Override
    public final void y(Editable editable) {
        byte b = this.a;
        ad8 ad8Var = this.d;
        switch (b) {
            case 0:
                jw3 jw3Var = ad8Var.S;
                ad8Var.a = editable;
                jw3Var.setText(editable);
                return;
            default:
                jw3 jw3Var2 = ad8Var.S;
                ad8Var.a = editable;
                jw3Var2.setText(editable);
                return;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
