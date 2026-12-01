package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public abstract class x12 extends FrameLayout {
    public boolean E;
    public int F;
    public final w12 G;
    public final w12 H;
    public final w12 I;
    public CharSequence a;
    public int b;
    public final ysb c;
    public final j22 d;
    public tb9 e;
    public int f;
    public int h;
    public boolean n;
    public boolean r;
    public final ArrayList s;
    public final ArrayList w;
    public final RectF x;
    public View y;

    public x12(j22 j22Var, ysb ysbVar, Context context) {
        super(context);
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new RectF();
        this.G = new w12(this, (byte) 0);
        this.H = new w12(this, (byte) 1);
        this.I = new w12(this, (byte) 2);
        this.c = ysbVar;
        this.d = j22Var;
    }

    public abstract void N(int i, int i2);

    public boolean Q(int i) {
        return false;
    }

    public boolean W(boolean z, int i, int i2, long j, boolean z2) {
        return false;
    }

    public boolean X() {
        return !(this instanceof p52);
    }

    public boolean Y() {
        return true;
    }

    public boolean Z() {
        return !(this instanceof g82);
    }

    public final void a(tb9 tb9Var) {
        j22 j22Var = this.d;
        if (j22Var.H4 != null) {
            j22Var.e.b(tb9Var);
        }
    }

    public boolean a0() {
        return !(this instanceof c52);
    }

    public boolean b() {
        if (getImeMode() == 0) {
            return true;
        }
        return false;
    }

    public boolean d() {
        return true;
    }

    public boolean e() {
        return true;
    }

    public void f(Canvas canvas, RectF rectF) {
        ArrayList arrayList = this.s;
        arrayList.clear();
        j(arrayList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            h(canvas, rectF, (View) arrayList.get(i), false);
        }
        arrayList.clear();
    }

    public final void g(Canvas canvas, RectF rectF) {
        int i = this.F;
        if (i >= 0) {
            this.F = i - 1;
            fl0.c(canvas, rectF, (View) this.w.get(i), this.G);
            return;
        }
        View view = this.y;
        RectF rectF2 = this.x;
        rectF2.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            matrix.mapRect(rectF2);
        }
        rectF2.offset(view.getLeft(), view.getTop());
        if (!RectF.intersects(rectF2, rectF)) {
            return;
        }
        if (this.E) {
            fl0.c(canvas, rectF, view, this.H);
        } else {
            drawChild(canvas, view, getDrawingTime());
        }
    }

    public int getButtonsHideOffset() {
        float f;
        if (q() != 0) {
            f = 12.0f;
        } else {
            f = 17.0f;
        }
        return gl.M(f);
    }

    public int getCurrentItemTop() {
        return 0;
    }

    public int getCustomActionBarBackground() {
        return 0;
    }

    public int getCustomBackground() {
        return 0;
    }

    public int getFirstOffset() {
        return 0;
    }

    public e22 getHeaderSpec() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.f = this.b;
        obj.j = this instanceof b82;
        obj.k = o();
        return obj;
    }

    public final CharSequence getHeaderTitle() {
        return this.a;
    }

    public int getImeMode() {
        return 0;
    }

    public RecyclerView getKeyboardList() {
        return this.e;
    }

    public int getListTopPadding() {
        return 0;
    }

    public int getOwnEmojiPadding() {
        return 0;
    }

    public View getOwnEmojiPanelView() {
        return null;
    }

    public int getOwnEmojiSearchPadding() {
        return 0;
    }

    public int getSelectedItemsCount() {
        return 0;
    }

    public int getSheetTopMoveDelta() {
        return gl.M(4.0f);
    }

    public ArrayList<cub> getThemeDescriptions() {
        return null;
    }

    public final void h(Canvas canvas, RectF rectF, View view, boolean z) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            ViewParent parent = view.getParent();
            while ((parent instanceof View) && parent != this) {
                arrayList.add((View) parent);
                parent = parent.getParent();
            }
            if (parent != this) {
                arrayList.clear();
                return;
            }
            boolean z2 = r11.a;
            this.y = view;
            this.E = z;
            this.F = arrayList.size() - 1;
            try {
                g(canvas, rectF);
            } finally {
                this.y = null;
                arrayList.clear();
            }
        }
    }

    public void j(ArrayList arrayList) {
        tb9 tb9Var = this.e;
        if (tb9Var != null) {
            arrayList.add(tb9Var);
        }
    }

    public boolean k() {
        return this instanceof c52;
    }

    public boolean l() {
        return this instanceof c52;
    }

    public boolean m() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p() {
        return false;
    }

    public int q() {
        return 0;
    }

    public boolean r() {
        return false;
    }

    public void setBlur3Capture(tb9 tb9Var) {
        j22 j22Var = this.d;
        if (j22Var.H4 != null) {
            j22Var.e.b(tb9Var);
        }
        this.e = tb9Var;
    }

    public final void setHeaderBackIcon(int i) {
        this.b = i;
        this.d.F(true);
    }

    public final void setHeaderTitle(CharSequence charSequence) {
        this.a = charSequence;
        this.d.F(true);
    }

    public boolean u(MotionEvent motionEvent) {
        return false;
    }

    public boolean x() {
        return false;
    }

    public boolean z() {
        return true;
    }

    public void A(boolean z) {
    }

    public void B() {
    }

    public void C() {
    }

    public void E(float f) {
    }

    public void F() {
    }

    public void H() {
    }

    public void I(boolean z) {
    }

    public void J(int i) {
    }

    public void K() {
    }

    public void M() {
    }

    public void O() {
    }

    public void P(int i) {
    }

    public void R(ky kyVar) {
    }

    public void S() {
    }

    public void T(x12 x12Var) {
    }

    public void U() {
    }

    public void V() {
    }

    public void b0(hq hqVar) {
    }

    public void c(Editable editable) {
    }

    public void i() {
    }

    public void n() {
    }

    public void s() {
    }

    public void t() {
    }

    public void w() {
    }

    public void y(int i) {
    }

    public void G(float f, float f2) {
    }
}
