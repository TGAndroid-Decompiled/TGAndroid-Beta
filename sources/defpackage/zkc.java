package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class zkc extends e {
    public final SparseArray a;
    public f36 b;
    public ykc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public zkc() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
    }

    public final void X() {
        float f;
        boolean z;
        float f2;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (xkcVar != null) {
                e eVar = xkcVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    float f3 = xkcVar.f;
                    float f4 = f * p;
                    xkcVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!xkcVar.d && p > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        xkcVar.d = true;
                    }
                    if (!xkcVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        xkcVar.e = true;
                    }
                    if (xkcVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (xkcVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        xkcVar.e = false;
                    }
                    boolean z5 = xkcVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        xkcVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        xkcVar.c = false;
                    }
                    if (xkcVar.d && ((f4 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onPause();
                        xkcVar.d = false;
                    }
                }
            }
        }
    }

    public abstract e Y(int i);

    public final void Z(int i) {
        SparseArray sparseArray = this.a;
        xkc xkcVar = (xkc) sparseArray.get(i);
        if (xkcVar != null) {
            e eVar = xkcVar.a;
            if (xkcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (xkcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e a0() {
        ykc ykcVar = this.c;
        if (ykcVar == null) {
            return null;
        }
        xkc xkcVar = (xkc) this.a.get(ykcVar.getCurrentPosition());
        if (xkcVar == null) {
            return null;
        }
        return xkcVar.a;
    }

    @Override
    public void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i);
            if (xkcVar != null) {
                e eVar = xkcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override
    public final void clearViews() {
        ykc ykcVar = this.c;
        if (ykcVar != null) {
            this.d = ykcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i);
            if (xkcVar != null) {
                e eVar = xkcVar.a;
                if (xkcVar.d) {
                    eVar.onPause();
                    xkcVar.d = false;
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
        kk6 kk6Var = (kk6) this;
        this.b = new f36((byte) 2, context, kk6Var);
        ykc ykcVar = new ykc(this, context);
        this.c = ykcVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = kk6Var.w;
            this.d = r2;
            i2 = r2;
        }
        ykcVar.setPosition(i2);
        this.c.setAdapter(new bn0((byte) 10, context, this));
        this.b.addView(this.c, que.c(-1.0f, -1));
        f36 f36Var = this.b;
        this.fragmentView = f36Var;
        lvb lvbVar = new lvb(this, (byte) 14);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(f36Var, lvbVar);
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
            xkc xkcVar = (xkc) sparseArray.valueAt(i);
            if (xkcVar != null) {
                e eVar = xkcVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        e a0 = a0();
        if (a0 != null && a0.fragmentView != null) {
            return a0.isLightStatusBar();
        }
        return super.isLightStatusBar();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public boolean onBackPressed(boolean z) {
        vna vnaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e a0 = a0();
            if (a0 != null) {
                vnaVar = a0.getSimpleActionBar();
            } else {
                vnaVar = null;
            }
            if (vnaVar != null && (vnaVar.a0 != null || (!vnaVar.M && vnaVar.L))) {
                if (z) {
                    vnaVar.E();
                    return false;
                }
            } else if (a0 == null || a0.onBackPressed(z)) {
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
        X();
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        X();
        checkSystemBarColors();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i);
            boolean z = xkcVar.b;
            e eVar = xkcVar.a;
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
        X();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e a0 = a0();
        if (a0 != null) {
            a0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        X();
    }

    @Override
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i);
            if (xkcVar != null) {
                e eVar = xkcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        yc4.g(e, true);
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
        X();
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
            xkc xkcVar = (xkc) sparseArray.valueAt(i2);
            if (xkcVar != null) {
                xkcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
