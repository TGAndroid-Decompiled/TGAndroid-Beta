package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.SecretMediaViewer;
public final class ya9 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ya9(gma gmaVar, jc9 jc9Var) {
        this.a = (byte) 15;
        this.b = gmaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 16:
                foa foaVar = (foa) this.b;
                AnimatorSet animatorSet = foaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    foaVar.h = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                tb9 tb9Var = (tb9) obj;
                View view = tb9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (tb9Var.g1()) {
                    tb9Var.invalidate();
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                ((wo9) obj).w = null;
                return;
            case 2:
                jt9 jt9Var = (jt9) obj;
                if (jt9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) jt9Var.getParent()).removeView(jt9Var);
                    return;
                }
                return;
            case 3:
                qz9 qz9Var = (qz9) obj;
                if (qz9Var.s != null) {
                    qz9Var.j();
                    qz9Var.s.invalidate();
                    qz9Var.e.invalidate();
                    qz9Var.invalidate();
                    qz9Var.s = null;
                    return;
                }
                return;
            case 4:
                ((vz9) obj).d = false;
                return;
            case 5:
                ((i2a) obj).P0.setVisibility(8);
                return;
            case 6:
                ((u2a) obj).d.Z.k0 = 1.0f;
                return;
            case 7:
                SecretMediaViewer secretMediaViewer = ((u2a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                return;
            case 8:
                h6a h6aVar = ((x4a) obj).e;
                h6aVar.T0.H = 0.0f;
                h6aVar.T0 = null;
                h6aVar.i0.invalidate();
                return;
            case 9:
                sl5.a();
                h6a h6aVar2 = (h6a) obj;
                e5a e5aVar = h6aVar2.i0;
                e5a e5aVar2 = h6aVar2.i0;
                e5aVar.setLayerType(0, null);
                y4a y4aVar = h6aVar2.g0;
                y4aVar.setLayerType(0, null);
                h6aVar2.f0.setLayerType(0, null);
                h6aVar2.c0.setLayerType(0, null);
                u72 u72Var = h6aVar2.o0;
                if (u72Var != null) {
                    u72Var.setLayerType(0, null);
                }
                View view2 = h6aVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                y4aVar.a();
                h6aVar2.e0.m(false);
                nr7.e().k(100, 512);
                h6aVar2.Y1.e();
                gl.d3(new er7(nr7.e(), (byte) 3));
                h6aVar2.f();
                h6aVar2.E(1.0f);
                for (int i2 = 0; i2 < e5aVar2.getChildCount(); i2++) {
                    View childAt = e5aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = h6aVar2.e0.b.getChildCount();
                    g04 g04Var = h6aVar2.e0;
                    if (i < childCount) {
                        View childAt2 = g04Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        g04Var.b.invalidate();
                        h6aVar2.l0.invalidate();
                        e5aVar2.invalidate();
                        return;
                    }
                }
            case 10:
                ((c8a) obj).N = null;
                return;
            case 11:
                m8a m8aVar = (m8a) obj;
                m8aVar.x = null;
                m8aVar.r = 1.0f;
                m8aVar.invalidate();
                return;
            case 12:
                zca zcaVar = (zca) obj;
                if (animator == zcaVar.h) {
                    zcaVar.h = null;
                    return;
                }
                return;
            case 13:
                ((wia) obj).f = null;
                return;
            case 14:
                aw8 aw8Var = (aw8) obj;
                if (aw8Var.getParent() != null) {
                    ((ViewGroup) aw8Var.getParent()).removeView(aw8Var);
                    return;
                }
                return;
            case 15:
                gma gmaVar = (gma) obj;
                sm4 sm4Var = gmaVar.c;
                sm4Var.setAlpha(1.0f);
                jc9.w0(sm4Var);
                gmaVar.a.removeView(sm4Var);
                return;
            case 16:
                foa foaVar = (foa) obj;
                AnimatorSet animatorSet = foaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    foaVar.h = null;
                    return;
                }
                return;
            case 17:
                ioa ioaVar = (ioa) obj;
                ioaVar.n.P0 = true;
                ioaVar.invalidate();
                return;
            case 18:
                vqa vqaVar = (vqa) obj;
                if (vqaVar.f == animator) {
                    vqaVar.f = null;
                    return;
                }
                return;
            case 19:
                lua luaVar = (lua) obj;
                Stack stack = luaVar.c;
                Iterator it = luaVar.h.iterator();
                while (it.hasNext()) {
                    hua huaVar = (hua) it.next();
                    if (stack.size() < luaVar.d) {
                        stack.push(huaVar);
                    }
                    it.remove();
                }
                Runnable runnable = luaVar.q;
                if (runnable != null) {
                    runnable.run();
                    luaVar.q = null;
                }
                luaVar.r = null;
                luaVar.invalidateSelf();
                return;
            case 20:
                pya pyaVar = (pya) obj;
                pyaVar.F = 1.0f;
                pyaVar.G = -1;
                oya oyaVar = pyaVar.I;
                if (oyaVar != null && (z = oyaVar.l) && z) {
                    oyaVar.l = false;
                    oyaVar.b();
                }
                pyaVar.H = null;
                return;
            case 21:
                th2 th2Var = ((a4b) obj).c;
                th2Var.setScaleX(1.0f);
                th2Var.setScaleY(1.0f);
                return;
            case 22:
                ((v6b) obj).b0.setVisibility(8);
                return;
            case 23:
                t7b t7bVar = (t7b) obj;
                t7b.F1(t7bVar, ((Float) t7bVar.x3.getAnimatedValue()).floatValue());
                t7bVar.x3 = null;
                return;
            case 24:
                t9b t9bVar = (t9b) obj;
                t9bVar.s1.setVisibility(8);
                t9bVar.v1.setImageDrawable(null);
                return;
            case 25:
                int i3 = 0;
                while (true) {
                    i65[] i65VarArr = (i65[]) obj;
                    if (i3 < i65VarArr.length) {
                        i65 i65Var = i65VarArr[i3];
                        if (i65Var != null) {
                            i65Var.c = false;
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            case 26:
                super.onAnimationEnd(animator);
                ((cab) obj).I = null;
                return;
            case 27:
            default:
                super.onAnimationEnd(animator);
                return;
            case 28:
                gcb gcbVar = (gcb) obj;
                gcbVar.J = false;
                gcbVar.I = 0.0f;
                gcbVar.invalidate();
                gcbVar.requestLayout();
                gcbVar.L.requestLayout();
                return;
            case 29:
                ((teb) obj).O = false;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                vz9 vz9Var = (vz9) obj;
                vz9Var.d = true;
                if (vz9Var.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) vz9Var.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            case 27:
                super.onAnimationStart(animator);
                mj9 mj9Var = (mj9) obj;
                r69 r69Var = ((gbb) ((ArrayList) mj9Var.d).get(mj9Var.c)).c;
                r69Var.M = 2;
                r69Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public ya9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
