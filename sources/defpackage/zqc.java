package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class zqc extends e {
    public final SparseArray a;
    public i46 b;
    public yqc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public zqc() {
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
            xqc xqcVar = (xqc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (xqcVar != null) {
                e eVar = xqcVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z2 = this.f;
                    if (z2) {
                        f = this.e;
                    } else {
                        f = 0.0f;
                    }
                    boolean z3 = this.h;
                    if (xqcVar.g <= 0.0f && o > 0.0f && z2) {
                        ((bp6) eVar).H();
                    }
                    xqcVar.g = o;
                    float f3 = xqcVar.f;
                    float f4 = f * o;
                    xqcVar.f = f4;
                    boolean z4 = true;
                    if (f4 > f3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!xqcVar.d && o > 0.0f && z2 && eVar.fragmentView != null) {
                        eVar.onResume();
                        xqcVar.d = true;
                    }
                    if (!xqcVar.e && ((f3 == 0.0f || f3 == 1.0f) && f3 != f4 && Math.abs(f3 - f4) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z, false);
                        xqcVar.e = true;
                    }
                    if (xqcVar.e && f3 != f4) {
                        if (z) {
                            f2 = f4;
                        } else {
                            f2 = 1.0f - f4;
                        }
                        eVar.onTransitionAnimationProgress(z, f2);
                    }
                    if (xqcVar.e && (f4 == 0.0f || f4 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z, false);
                        xqcVar.e = false;
                    }
                    boolean z5 = xqcVar.c;
                    if (!z5 && f4 >= 1.0f) {
                        eVar.onBecomeFullyVisible();
                        xqcVar.c = true;
                    } else {
                        z4 = z5;
                    }
                    if (z4 && ((f4 == 0.0f && !z3) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        xqcVar.c = false;
                    }
                    if (xqcVar.d && ((f4 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onPause();
                        xqcVar.d = false;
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
            xqc xqcVar = (xqc) sparseArray.valueAt(i);
            if (xqcVar != null) {
                e eVar = xqcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        xqc xqcVar = (xqc) sparseArray.get(i);
        if (xqcVar != null) {
            e eVar = xqcVar.a;
            if (xqcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (xqcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        yqc yqcVar = this.c;
        if (yqcVar == null) {
            return null;
        }
        xqc xqcVar = (xqc) this.a.get(yqcVar.getCurrentPosition());
        if (xqcVar == null) {
            return null;
        }
        return xqcVar.a;
    }

    @Override
    public final void clearViews() {
        yqc yqcVar = this.c;
        if (yqcVar != null) {
            this.d = yqcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            xqc xqcVar = (xqc) sparseArray.valueAt(i);
            if (xqcVar != null) {
                e eVar = xqcVar.a;
                if (xqcVar.d) {
                    eVar.onPause();
                    xqcVar.d = false;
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
        cp6 cp6Var = (cp6) this;
        this.b = new i46((byte) 3, context, cp6Var);
        yqc yqcVar = new yqc(this, context);
        this.c = yqcVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = cp6Var.w;
            this.d = r2;
            i2 = r2;
        }
        yqcVar.setPosition(i2);
        this.c.setAdapter(new jo0((byte) 10, context, this));
        this.b.addView(this.c, k1f.c(-1.0f, -1));
        i46 i46Var = this.b;
        this.fragmentView = i46Var;
        j1c j1cVar = new j1c(this, (byte) 14);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(i46Var, j1cVar);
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
            xqc xqcVar = (xqc) sparseArray.valueAt(i);
            if (xqcVar != null) {
                e eVar = xqcVar.a;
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
        xta xtaVar;
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            e c0 = c0();
            if (c0 != null) {
                xtaVar = c0.getSimpleActionBar();
            } else {
                xtaVar = null;
            }
            if (xtaVar != null && (xtaVar.f0 != null || (!xtaVar.O && xtaVar.N))) {
                if (z) {
                    xtaVar.R();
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
            xqc xqcVar = (xqc) sparseArray.valueAt(i);
            boolean z = xqcVar.b;
            e eVar = xqcVar.a;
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
            xqc xqcVar = (xqc) sparseArray.valueAt(i);
            if (xqcVar != null) {
                e eVar = xqcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        mf4.g(e, true);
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
            xqc xqcVar = (xqc) sparseArray.valueAt(i2);
            if (xqcVar != null) {
                xqcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
