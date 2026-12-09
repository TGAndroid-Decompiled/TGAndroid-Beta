package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class waa implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final zaa d;

    public waa(zaa zaaVar, HashSet hashSet, Runnable runnable) {
        this.d = zaaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        zaa zaaVar = this.d;
        ArrayList arrayList = zaaVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (zaaVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                zaaVar.a((mi5) k10.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
