package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class ypc extends e {
    public final SparseArray a;
    public k66 b;
    public xpc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public ypc() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
    }

    public final void Z() {
        float f;
        boolean z;
        float f2;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            wpc wpcVar = (wpc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (wpcVar != null) {
                e eVar = wpcVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (wpcVar.g <= 0.0f && p > 0.0f && z2) {
                        ((pn6) eVar).G();
                    }
                    wpcVar.g = p;
                    float f3 = wpcVar.f;
                    float f4 = f * p;
                    wpcVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!wpcVar.d && p > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        wpcVar.d = true;
                    }
                    if (!wpcVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        wpcVar.e = true;
                    }
                    if (wpcVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (wpcVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        wpcVar.e = false;
                    }
                    boolean z5 = wpcVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        wpcVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        wpcVar.c = false;
                    }
                    if (wpcVar.d && ((f4 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onPause();
                        wpcVar.d = false;
                    }
                }
            }
        }
    }

    public abstract e a0(int i);

    @Override
    public void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            wpc wpcVar = (wpc) sparseArray.valueAt(i);
            if (wpcVar != null) {
                e eVar = wpcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        wpc wpcVar = (wpc) sparseArray.get(i);
        if (wpcVar != null) {
            e eVar = wpcVar.a;
            if (wpcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (wpcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        xpc xpcVar = this.c;
        if (xpcVar == null) {
            return null;
        }
        wpc wpcVar = (wpc) this.a.get(xpcVar.getCurrentPosition());
        if (wpcVar == null) {
            return null;
        }
        return wpcVar.a;
    }

    @Override
    public final void clearViews() {
        xpc xpcVar = this.c;
        if (xpcVar != null) {
            this.d = xpcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            wpc wpcVar = (wpc) sparseArray.valueAt(i);
            if (wpcVar != null) {
                e eVar = wpcVar.a;
                if (wpcVar.d) {
                    eVar.onPause();
                    wpcVar.d = false;
                }
                eVar.clearViews();
            }
        }
        super.clearViews();
    }

    @Override
    public final a createActionBar(Context context) {
        return null;
    }

    @Override
    public View createView(Context context) {
        this.hasOwnBackground = true;
        qn6 qn6Var = (qn6) this;
        this.b = new k66((byte) 2, context, qn6Var);
        xpc xpcVar = new xpc(this, context);
        this.c = xpcVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = qn6Var.w;
            this.d = r2;
            i2 = r2;
        }
        xpcVar.setPosition(i2);
        this.c.setAdapter(new zn0((byte) 10, context, this));
        this.b.addView(this.c, j0f.c(-1.0f, -1));
        k66 k66Var = this.b;
        this.fragmentView = k66Var;
        t0c t0cVar = new t0c(this, (byte) 13);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(k66Var, t0cVar);
        return this.fragmentView;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            wpc wpcVar = (wpc) sparseArray.valueAt(i);
            if (wpcVar != null) {
                e eVar = wpcVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        e c0 = c0();
        if (c0 != null && c0.fragmentView != null) {
            return c0.isLightStatusBar();
        }
        return super.isLightStatusBar();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public boolean onBackPressed(boolean z) {
        nsa nsaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e c0 = c0();
            if (c0 != null) {
                nsaVar = c0.getSimpleActionBar();
            } else {
                nsaVar = null;
            }
            if (nsaVar != null && (nsaVar.f0 != null || (!nsaVar.O && nsaVar.N))) {
                if (z) {
                    nsaVar.R();
                    return false;
                }
            } else if (c0 == null || c0.onBackPressed(z)) {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        this.e = 0.0f;
        this.h = false;
        Z();
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        Z();
        checkSystemBarColors();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            wpc wpcVar = (wpc) sparseArray.valueAt(i);
            boolean z = wpcVar.b;
            e eVar = wpcVar.a;
            if (z) {
                eVar.onFragmentDestroy();
                eVar.setParentLayout(null);
            }
        }
        sparseArray.clear();
    }

    @Override
    public void onPause() {
        super.onPause();
        this.f = false;
        Z();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e c0 = c0();
        if (c0 != null) {
            c0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        Z();
    }

    @Override
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            wpc wpcVar = (wpc) sparseArray.valueAt(i);
            if (wpcVar != null) {
                e eVar = wpcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        if (!z) {
            f = 1.0f - f;
        }
        this.e = f;
        Z();
    }

    @Override
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        super.setTitleOverlayText(str, i, runnable);
        this.n = str;
        this.r = i;
        this.s = runnable;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            wpc wpcVar = (wpc) sparseArray.valueAt(i2);
            if (wpcVar != null) {
                wpcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
