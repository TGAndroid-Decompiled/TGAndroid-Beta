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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public abstract class xca extends m8 {
    public boolean A;
    public uca B;
    public bca C;
    public boolean D;
    public int E;
    public int F;
    public ArrayList G;
    public rca o;
    public TextView p;
    public boolean q;
    public TLRPC.Peer r;
    public TLRPC.TL_channels_sendAsPeers s;
    public g56 t;
    public View u;
    public tb9 v;
    public b86 w;
    public Boolean x;
    public boolean y;
    public ArrayList z;

    @Override
    public void dismiss() {
        if (this.A) {
            return;
        }
        uca ucaVar = this.B;
        if (ucaVar != null && ucaVar.getAlpha() == 1.0f) {
            this.B.animate().alpha(0.0f).setDuration(150L).setListener(new ji8(this, (WindowManager) this.B.getContext().getSystemService("window"), (byte) 16));
        }
        this.A = true;
        d(true);
    }

    public final void k(List list, Context context, ov1 ov1Var, he heVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.y) {
            if (tL_sendAsPeer.premium_required && !bgc.h(bgc.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.B == null) {
                    this.B = new uca(this, context);
                }
                bca bcaVar = this.C;
                if (bcaVar != null) {
                    gl.r(bcaVar);
                }
                if (this.B.getParent() == null) {
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.height = -1;
                    layoutParams.width = -1;
                    layoutParams.format = -3;
                    layoutParams.type = 99;
                    layoutParams.flags |= Integer.MIN_VALUE;
                    if (Build.VERSION.SDK_INT >= 28) {
                        layoutParams.layoutInDisplayCutoutMode = 1;
                    }
                    gl.t3(windowManager, this.B, layoutParams);
                    windowManager.addView(this.B, layoutParams);
                }
                if (ov1Var != null) {
                    uca ucaVar = this.B;
                    mv1 mv1Var = ov1Var.Da;
                    bca bcaVar2 = new bca(this, ov1Var, (byte) 2);
                    ?? t21Var = new t21(context, mv1Var);
                    Drawable drawable = context.getDrawable(2131232318);
                    ne0 ne0Var = t21Var.a;
                    ne0Var.setImageDrawable(drawable);
                    int themedColor = t21Var.getThemedColor(ctb.yj);
                    t21Var.c = themedColor;
                    ne0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    t21Var.b.setText(gl.T2(ve6.M0(2131745375, null)));
                    f31 f31Var = new f31(mv1Var, context, true);
                    f31Var.e(ve6.M0(2131745374, null));
                    f31Var.b = bcaVar2;
                    t21Var.setButton(f31Var);
                    h31 f = h31.f(ucaVar, t21Var, 1500);
                    f.e.addCallback(new vca(this, f));
                    f.j();
                }
                bca bcaVar3 = new bca(this, windowManager, (byte) 3);
                this.C = bcaVar3;
                gl.e3(bcaVar3, 2500L);
                return;
            }
            this.y = true;
            tb9 tb9Var = this.v;
            wca wcaVar = (wca) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) heVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) heVar.c;
            fg7 fg7Var = (fg7) heVar.d;
            int i2 = ChatActivityEnterView.X7;
            if (chatActivityEnterView.r0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.H2(true);
            mz1 mz1Var = chatActivityEnterView.O3;
            if (mz1Var == null || !mz1Var.E0(bh3.n(peer))) {
                long j = chatActivityEnterView.F3;
                long n = bh3.n(peer);
                TLRPC.ChatFull N0 = fg7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = fg7Var.y1(n);
                    fg7Var.getMessagesStorage().P1(N0, false);
                    fg7Var.getNotificationCenter().k(nr7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = fg7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = fg7Var.j1(n);
                fg7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new oa7(fg7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            vqa vqaVar = wcaVar.a;
            boolean isSelected = vqaVar.isSelected();
            vqaVar.getLocationInWindow(iArr);
            vqaVar.a(true, true);
            vqa vqaVar2 = new vqa(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = fg7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    vqaVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = fg7Var.X1(Long.valueOf(j4))) != null) {
                    vqaVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < tb9Var.getChildCount(); i3++) {
                View childAt = tb9Var.getChildAt(i3);
                if ((childAt instanceof wca) && childAt != wcaVar) {
                    ((wca) childAt).a.a(false, true);
                }
            }
            po1 po1Var = new po1(chatActivityEnterView, vqaVar2, iArr, wcaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            gl.e3(po1Var, j3);
        }
    }

    public final void l(tua... tuaVarArr) {
        rca rcaVar = this.o;
        g56 g56Var = this.t;
        ArrayList arrayList = this.z;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((tua) obj).d();
        }
        arrayList.clear();
        g56Var.setPivotX(gl.M(8.0f));
        g56Var.setPivotY(g56Var.getMeasuredHeight() - gl.M(8.0f));
        rcaVar.setPivotX(0.0f);
        rcaVar.setPivotY(0.0f);
        g56Var.setScaleX(1.0f);
        g56Var.setScaleY(1.0f);
        rcaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        tua tuaVar = new tua(g56Var, tua.q);
        tuaVar.m = pp1.j(0.25f, 750.0f, 1.0f);
        tuaVar.b(new zt3(this) {
            public final xca b;

            {
                this.b = this;
            }

            @Override
            public final void a(tua tuaVar2, float f, float f2) {
                byte b = r2;
                xca xcaVar = this.b;
                switch (b) {
                    case 0:
                        xcaVar.o.setScaleX(1.0f / f);
                        return;
                    default:
                        xcaVar.o.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        tua tuaVar2 = new tua(g56Var, tua.r);
        tuaVar2.m = pp1.j(0.25f, 750.0f, 1.0f);
        boolean z = true;
        tuaVar2.b(new zt3(this) {
            public final xca b;

            {
                this.b = this;
            }

            @Override
            public final void a(tua tuaVar22, float f, float f2) {
                byte b = r2;
                xca xcaVar = this.b;
                switch (b) {
                    case 0:
                        xcaVar.o.setScaleX(1.0f / f);
                        return;
                    default:
                        xcaVar.o.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        xt3 xt3Var = tua.v;
        tua tuaVar3 = new tua(g56Var, xt3Var);
        tuaVar3.m = pp1.j(0.0f, 750.0f, 1.0f);
        tua tuaVar4 = new tua(rcaVar, xt3Var);
        tuaVar4.m = pp1.j(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(tuaVar, tuaVar2, tuaVar3, tuaVar4));
        for (tua tuaVar5 : tuaVarArr) {
            if (tuaVar5 != null) {
                arrayList3.add(tuaVar5);
            }
        }
        if (tuaVarArr.length <= 0) {
            z = false;
        }
        this.q = z;
        ((tua) arrayList3.get(0)).a(new tw0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            tua tuaVar6 = (tua) obj2;
            arrayList.add(tuaVar6);
            tuaVar6.a(new j21(this, tuaVar6, (byte) 5));
            tuaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.E = i2;
        this.F = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
