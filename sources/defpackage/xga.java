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
public abstract class xga extends o8 {
    public ArrayList A;
    public boolean B;
    public uga C;
    public ty9 D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public rga p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public q86 u;
    public View v;
    public ag9 w;
    public lb6 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        uga ugaVar = this.C;
        if (ugaVar != null && ugaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new w88(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 18));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, gw1 gw1Var, cf cfVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.z) {
            if (tL_sendAsPeer.premium_required && !wkc.h(wkc.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new uga(this, context);
                }
                ty9 ty9Var = this.D;
                if (ty9Var != null) {
                    bm.r(ty9Var);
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
                    bm.v3(windowManager, this.C, layoutParams);
                    windowManager.addView(this.C, layoutParams);
                }
                if (gw1Var != null) {
                    uga ugaVar = this.C;
                    ew1 ew1Var = gw1Var.Ga;
                    ty9 ty9Var2 = new ty9(this, gw1Var, (byte) 21);
                    ?? q31Var = new q31(context, ew1Var);
                    Drawable drawable = context.getDrawable(2131232320);
                    mf0 mf0Var = q31Var.a;
                    mf0Var.setImageDrawable(drawable);
                    int themedColor = q31Var.getThemedColor(vxb.qj);
                    q31Var.c = themedColor;
                    mf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    q31Var.b.setText(bm.V2(fi6.M0(2131745289, null)));
                    c41 c41Var = new c41(ew1Var, context, true);
                    c41Var.e(fi6.M0(2131745288, null));
                    c41Var.b = ty9Var2;
                    q31Var.setButton(c41Var);
                    e41 f = e41.f(ugaVar, q31Var, 1500);
                    f.e.addCallback(new vga(this, f));
                    f.j();
                }
                ty9 ty9Var3 = new ty9(this, windowManager, (byte) 22);
                this.D = ty9Var3;
                bm.g3(ty9Var3, 2500L);
                return;
            }
            this.z = true;
            ag9 ag9Var = this.w;
            wga wgaVar = (wga) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) cfVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) cfVar.c;
            ij7 ij7Var = (ij7) cfVar.d;
            int i2 = ChatActivityEnterView.U7;
            if (chatActivityEnterView.r0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.F2(true);
            e02 e02Var = chatActivityEnterView.O3;
            if (e02Var == null || !e02Var.s0(ri3.n(peer))) {
                long j = chatActivityEnterView.F3;
                long n = ri3.n(peer);
                TLRPC.ChatFull N0 = ij7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = ij7Var.y1(n);
                    ij7Var.getMessagesStorage().R1(N0, false);
                    ij7Var.getNotificationCenter().k(ov7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = ij7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = ij7Var.j1(n);
                ij7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new qd7(ij7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            jva jvaVar = wgaVar.a;
            boolean isSelected = jvaVar.isSelected();
            jvaVar.getLocationInWindow(iArr);
            jvaVar.a(true, true);
            jva jvaVar2 = new jva(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = ij7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    jvaVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = ij7Var.X1(Long.valueOf(j4))) != null) {
                    jvaVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < ag9Var.getChildCount(); i3++) {
                View childAt = ag9Var.getChildAt(i3);
                if ((childAt instanceof wga) && childAt != wgaVar) {
                    ((wga) childAt).a.a(false, true);
                }
            }
            kp1 kp1Var = new kp1(chatActivityEnterView, jvaVar2, iArr, wgaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            bm.g3(kp1Var, j3);
        }
    }

    public final void l(jza... jzaVarArr) {
        rga rgaVar = this.p;
        q86 q86Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((jza) obj).d();
        }
        arrayList.clear();
        q86Var.setPivotX(bm.M(8.0f));
        q86Var.setPivotY(q86Var.getMeasuredHeight() - bm.M(8.0f));
        rgaVar.setPivotX(0.0f);
        rgaVar.setPivotY(0.0f);
        q86Var.setScaleX(1.0f);
        q86Var.setScaleY(1.0f);
        rgaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        jza jzaVar = new jza(q86Var, jza.q);
        jzaVar.m = ds1.n(0.25f, 750.0f, 1.0f);
        jzaVar.b(new ov3(this) {
            public final xga b;

            {
                this.b = this;
            }

            @Override
            public final void a(jza jzaVar2, float f, float f2) {
                byte b = r2;
                xga xgaVar = this.b;
                switch (b) {
                    case 0:
                        xgaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        xgaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        jza jzaVar2 = new jza(q86Var, jza.r);
        jzaVar2.m = ds1.n(0.25f, 750.0f, 1.0f);
        boolean z = true;
        jzaVar2.b(new ov3(this) {
            public final xga b;

            {
                this.b = this;
            }

            @Override
            public final void a(jza jzaVar22, float f, float f2) {
                byte b = r2;
                xga xgaVar = this.b;
                switch (b) {
                    case 0:
                        xgaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        xgaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        mv3 mv3Var = jza.v;
        jza jzaVar3 = new jza(q86Var, mv3Var);
        jzaVar3.m = ds1.n(0.0f, 750.0f, 1.0f);
        jza jzaVar4 = new jza(rgaVar, mv3Var);
        jzaVar4.m = ds1.n(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(jzaVar, jzaVar2, jzaVar3, jzaVar4));
        for (jza jzaVar5 : jzaVarArr) {
            if (jzaVar5 != null) {
                arrayList3.add(jzaVar5);
            }
        }
        if (jzaVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((jza) arrayList3.get(0)).a(new qx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            jza jzaVar6 = (jza) obj2;
            arrayList.add(jzaVar6);
            jzaVar6.a(new g31(this, jzaVar6, (byte) 5));
            jzaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
