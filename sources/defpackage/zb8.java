package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class zb8 implements od8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final cc8 d;

    public zb8(cc8 cc8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = cc8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final void b() {
        byte b = this.a;
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void h(Editable editable) {
        byte b = this.a;
        cc8 cc8Var = this.d;
        switch (b) {
            case 0:
                tv3 tv3Var = cc8Var.P;
                cc8Var.a = editable;
                tv3Var.setText(editable);
                return;
            default:
                tv3 tv3Var2 = cc8Var.P;
                cc8Var.a = editable;
                tv3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        cc8 cc8Var = this.d;
        switch (b) {
            case 0:
                cc8Var.removeSelfFromStack();
                if (!z) {
                    cc8Var.Z(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                cc8Var.removeSelfFromStack();
                if (!z) {
                    cc8Var.Z(hashMap, arrayList, z2, i);
                    return;
                }
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    private final void e() {
    }

    private final void f() {
    }
}
