package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class ya8 implements oc8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final bb8 d;

    public ya8(bb8 bb8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = bb8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void k() {
        byte b = this.a;
    }

    @Override
    public final void l(Editable editable) {
        byte b = this.a;
        bb8 bb8Var = this.d;
        switch (b) {
            case 0:
                vu3 vu3Var = bb8Var.P;
                bb8Var.a = editable;
                vu3Var.setText(editable);
                return;
            default:
                vu3 vu3Var2 = bb8Var.P;
                bb8Var.a = editable;
                vu3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void p() {
        byte b = this.a;
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        bb8 bb8Var = this.d;
        switch (b) {
            case 0:
                bb8Var.removeSelfFromStack();
                if (!z) {
                    bb8Var.Z(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                bb8Var.removeSelfFromStack();
                if (!z) {
                    bb8Var.Z(hashMap, arrayList, z2, i);
                    return;
                }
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
