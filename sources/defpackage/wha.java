package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.Components.ChatActivityEnterView;
public abstract class wha extends m8 {
    public ArrayList A;
    public boolean B;
    public tx5 C;
    public t8a D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public sha p;
    public TextView q;
    public boolean r;
    public ukc s;
    public i9d t;
    public tx5 u;
    public View v;
    public ch9 w;
    public xb6 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        tx5 tx5Var = this.C;
        if (tx5Var != null && tx5Var.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new wa8(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 19));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, yv1 yv1Var, ag agVar, View view, int i) {
        k2d b2;
        kqc kqcVar = (kqc) list.get(i);
        if (!this.z) {
            if (kqcVar.premium_required && !t9f.h(t9f.w0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new tx5((byte) 25, context, this);
                }
                t8a t8aVar = this.D;
                if (t8aVar != null) {
                    nm.r(t8aVar);
                }
                if (this.C.getParent() == null) {
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.height = -1;
                    layoutParams.width = -1;
                    layoutParams.format = -3;
                    layoutParams.type = 99;
                    layoutParams.flags |= Integer.MIN_VALUE;
                    if (Build.VERSION.SDK_INT >= 28) {
                        layoutParams.layoutInDisplayCutoutMode = 1;
                    }
                    nm.x3(windowManager, this.C, layoutParams);
                    windowManager.addView(this.C, layoutParams);
                }
                if (yv1Var != null) {
                    tx5 tx5Var = this.C;
                    wv1 wv1Var = yv1Var.Na;
                    t8a t8aVar2 = new t8a(this, yv1Var, (byte) 9);
                    ?? a41Var = new a41(context, wv1Var);
                    Drawable drawable = context.getDrawable(2131232325);
                    cg0 cg0Var = a41Var.a;
                    cg0Var.setImageDrawable(drawable);
                    int themedColor = a41Var.getThemedColor(yle.qj);
                    a41Var.c = themedColor;
                    cg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    a41Var.b.setText(nm.X2(fj6.M0(2131745178, null)));
                    m41 m41Var = new m41(wv1Var, context, true);
                    m41Var.e(fj6.M0(2131745177, null));
                    m41Var.b = t8aVar2;
                    a41Var.setButton(m41Var);
                    o41 f = o41.f(tx5Var, a41Var, 1500);
                    f.e.addCallback(new uha(this, f));
                    f.j();
                }
                t8a t8aVar3 = new t8a(this, windowManager, (byte) 10);
                this.D = t8aVar3;
                nm.i3(t8aVar3, 2500L);
                return;
            }
            this.z = true;
            ch9 ch9Var = this.w;
            vha vhaVar = (vha) view;
            ukc ukcVar = kqcVar.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) agVar.b;
            dxb dxbVar = (dxb) agVar.c;
            mk7 mk7Var = (mk7) agVar.d;
            float f2 = ChatActivityEnterView.s9;
            if (chatActivityEnterView.u0 == null) {
                return;
            }
            if (dxbVar != null) {
                dxbVar.default_send_as = ukcVar;
            }
            chatActivityEnterView.O2(true);
            zz1 zz1Var = chatActivityEnterView.R3;
            if (zz1Var == null || !zz1Var.m0(gj3.n(ukcVar))) {
                long j = chatActivityEnterView.I3;
                long n = gj3.n(ukcVar);
                dxb P0 = mk7Var.P0(-j);
                if (P0 != null) {
                    P0.default_send_as = mk7Var.C1(n);
                    mk7Var.getMessagesStorage().U1(P0, false);
                    mk7Var.getNotificationCenter().k(ex7.F, Long.valueOf(j), P0.default_send_as);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = mk7Var.n1(j);
                tLMethod.send_as = mk7Var.n1(n);
                mk7Var.getConnectionsManager().sendRequest(tLMethod, new pe7(mk7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            rva rvaVar = vhaVar.a;
            boolean isSelected = rvaVar.isSelected();
            rvaVar.getLocationInWindow(iArr);
            rvaVar.a(true, true);
            rva rvaVar2 = new rva(chatActivityEnterView.getContext());
            long j2 = ukcVar.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                bxb O0 = mk7Var.O0(Long.valueOf(j2));
                if (O0 != null) {
                    rvaVar2.setAvatar(O0);
                }
            } else {
                long j4 = ukcVar.user_id;
                if (j4 != 0 && (b2 = mk7Var.b2(Long.valueOf(j4))) != null) {
                    rvaVar2.setAvatar(b2);
                }
            }
            for (int i2 = 0; i2 < ch9Var.getChildCount(); i2++) {
                View childAt = ch9Var.getChildAt(i2);
                if ((childAt instanceof vha) && childAt != vhaVar) {
                    ((vha) childAt).a.a(false, true);
                }
            }
            qp1 qp1Var = new qp1(chatActivityEnterView, rvaVar2, iArr, vhaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            nm.i3(qp1Var, j3);
        }
    }

    public final void l(sza... szaVarArr) {
        sha shaVar = this.p;
        tx5 tx5Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((sza) obj).d();
        }
        arrayList.clear();
        tx5Var.setPivotX(nm.M(8.0f));
        tx5Var.setPivotY(tx5Var.getMeasuredHeight() - nm.M(8.0f));
        shaVar.setPivotX(0.0f);
        shaVar.setPivotY(0.0f);
        tx5Var.setScaleX(1.0f);
        tx5Var.setScaleY(1.0f);
        shaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        sza szaVar = new sza(tx5Var, sza.q);
        szaVar.m = oq1.k(0.25f, 750.0f, 1.0f);
        szaVar.b(new gw3(this) {
            public final wha b;

            {
                this.b = this;
            }

            @Override
            public final void a(sza szaVar2, float f, float f2) {
                byte b = r2;
                wha whaVar = this.b;
                switch (b) {
                    case 0:
                        whaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        whaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        sza szaVar2 = new sza(tx5Var, sza.r);
        szaVar2.m = oq1.k(0.25f, 750.0f, 1.0f);
        boolean z = true;
        szaVar2.b(new gw3(this) {
            public final wha b;

            {
                this.b = this;
            }

            @Override
            public final void a(sza szaVar22, float f, float f2) {
                byte b = r2;
                wha whaVar = this.b;
                switch (b) {
                    case 0:
                        whaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        whaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        ew3 ew3Var = sza.v;
        sza szaVar3 = new sza(tx5Var, ew3Var);
        szaVar3.m = oq1.k(0.0f, 750.0f, 1.0f);
        sza szaVar4 = new sza(shaVar, ew3Var);
        szaVar4.m = oq1.k(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(szaVar, szaVar2, szaVar3, szaVar4));
        for (sza szaVar5 : szaVarArr) {
            if (szaVar5 != null) {
                arrayList3.add(szaVar5);
            }
        }
        if (szaVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((sza) arrayList3.get(0)).a(new yx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            sza szaVar6 = (sza) obj2;
            arrayList.add(szaVar6);
            szaVar6.a(new r31(this, szaVar6, (byte) 5));
            szaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
