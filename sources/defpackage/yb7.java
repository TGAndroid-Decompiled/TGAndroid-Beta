package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yb7 extends FrameLayout implements zu7, fwb {
    public static final vb7 n;
    public static final vb7 r;
    public final int a;
    public final lf0 b;
    public final qua c;
    public final TextView d;
    public final zc0 e;
    public final nab f;
    public TLObject h;

    static {
        int i = nwb.y6;
        n = new vb7(2131232244, i);
        r = new vb7(2131231947, i);
    }

    public yb7(Context context) {
        super(context);
        int i;
        this.a = njc.t0;
        this.e = new zc0((iwb) null);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(bm.M(18.0f));
        qua quaVar = new qua(context);
        this.c = quaVar;
        quaVar.setTextSize(16);
        quaVar.setEllipsizeByGradient(!kh6.a0);
        quaVar.setImportantForAccessibility(2);
        lxb.W(quaVar, nwb.E8, null);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        quaVar.setGravity(i);
        this.f = new nab(this);
        quaVar.setDrawablePadding(bm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        lxb.X(textView, nwb.y6, null);
        textView.setGravity(kh6.a0 ? 5 : 3);
        if (kh6.a0) {
            addView(lf0Var, k1f.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(quaVar, k1f.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, k1f.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(lf0Var, k1f.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(quaVar, k1f.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, k1f.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        vb7 vb7Var;
        this.h = tLObject;
        om a = this.f.a(tLObject, nwb.x0(null, nwb.z9, false), false);
        qua quaVar = this.c;
        quaVar.i(a);
        if (tLObject != null) {
            zc0 zc0Var = this.e;
            zc0Var.o(tLObject);
            this.b.n(ws5.m(this.a, 1, tLObject), "50_50", zc0Var, tLObject);
            quaVar.l(sx2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            quaVar.setTranslationY(bm.M(9.0f));
            return;
        }
        if (z) {
            vb7Var = r;
        } else {
            vb7Var = n;
        }
        textView.setText(TextUtils.concat(vb7Var.a(getContext(), null), kh6.O(i)));
        textView.setVisibility(0);
        quaVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.z9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == dv7.r5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, nwb.x0(null, nwb.z9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        dv7.f(this.a).b(this, dv7.r5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        dv7.f(this.a).n(this, dv7.r5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = kh6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = k10.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        nab nabVar = this.f;
        if (nabVar != null) {
            try {
                om omVar = nabVar.a;
                if (omVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int x0 = nwb.x0(null, nwb.z9, false);
                    Integer num = omVar.G;
                    if (num != null && num.intValue() != x0) {
                        omVar.k(Integer.valueOf(x0));
                        qua quaVar = this.c;
                        if (quaVar != null) {
                            quaVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }
}
