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
import org.telegram.tlgen.TLMethod_messages_saveDefaultSendAs;
import org.telegram.ui.Components.ChatActivityEnterView;
public abstract class zia extends o8 {
    public ArrayList A;
    public boolean B;
    public wia C;
    public ay9 D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public tia p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public bm6 u;
    public View v;
    public bi9 w;
    public cc6 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        wia wiaVar = this.C;
        if (wiaVar != null && wiaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new sa8(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 18));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, zv1 zv1Var, cf cfVar, View view, int i) {
        TLRPC.User Z1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.z) {
            if (tL_sendAsPeer.premium_required && !znc.h(znc.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new wia(this, context);
                }
                ay9 ay9Var = this.D;
                if (ay9Var != null) {
                    bm.r(ay9Var);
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
                    bm.w3(windowManager, this.C, layoutParams);
                    windowManager.addView(this.C, layoutParams);
                }
                if (zv1Var != null) {
                    wia wiaVar = this.C;
                    xv1 xv1Var = zv1Var.Ia;
                    ay9 ay9Var2 = new ay9(this, zv1Var, (byte) 27);
                    ?? n31Var = new n31(context, xv1Var);
                    Drawable drawable = context.getDrawable(2131232324);
                    mf0 mf0Var = n31Var.a;
                    mf0Var.setImageDrawable(drawable);
                    int themedColor = n31Var.getThemedColor(p0c.qj);
                    n31Var.c = themedColor;
                    mf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    n31Var.b.setText(bm.W2(wi6.M0(2131745239, null)));
                    z31 z31Var = new z31(xv1Var, context, true);
                    z31Var.e(wi6.M0(2131745238, null));
                    z31Var.b = ay9Var2;
                    n31Var.setButton(z31Var);
                    b41 f = b41.f(wiaVar, n31Var, 1500);
                    f.e.addCallback(new xia(this, f));
                    f.j();
                }
                ay9 ay9Var3 = new ay9(this, windowManager, (byte) 28);
                this.D = ay9Var3;
                bm.h3(ay9Var3, 2500L);
                return;
            }
            this.z = true;
            bi9 bi9Var = this.w;
            yia yiaVar = (yia) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) cfVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) cfVar.c;
            pk7 pk7Var = (pk7) cfVar.d;
            int i2 = ChatActivityEnterView.V7;
            if (chatActivityEnterView.r0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.G2(true);
            xz1 xz1Var = chatActivityEnterView.O3;
            if (xz1Var == null || !xz1Var.u0(qi3.n(peer))) {
                long j = chatActivityEnterView.F3;
                long n = qi3.n(peer);
                TLRPC.ChatFull N0 = pk7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = pk7Var.A1(n);
                    pk7Var.getMessagesStorage().S1(N0, false);
                    pk7Var.getNotificationCenter().k(xw7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLMethod_messages_saveDefaultSendAs tLMethod_messages_saveDefaultSendAs = new TLMethod_messages_saveDefaultSendAs();
                tLMethod_messages_saveDefaultSendAs.peer = pk7Var.l1(j);
                tLMethod_messages_saveDefaultSendAs.send_as = pk7Var.l1(n);
                pk7Var.getConnectionsManager().sendRequest(tLMethod_messages_saveDefaultSendAs, new ve7(pk7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            oxa oxaVar = yiaVar.a;
            boolean isSelected = oxaVar.isSelected();
            oxaVar.getLocationInWindow(iArr);
            oxaVar.a(true, true);
            oxa oxaVar2 = new oxa(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = pk7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    oxaVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (Z1 = pk7Var.Z1(Long.valueOf(j4))) != null) {
                    oxaVar2.setAvatar(Z1);
                }
            }
            for (int i3 = 0; i3 < bi9Var.getChildCount(); i3++) {
                View childAt = bi9Var.getChildAt(i3);
                if ((childAt instanceof yia) && childAt != yiaVar) {
                    ((yia) childAt).a.a(false, true);
                }
            }
            hp1 hp1Var = new hp1(chatActivityEnterView, oxaVar2, iArr, yiaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            bm.h3(hp1Var, j3);
        }
    }

    public final void l(l1b... l1bVarArr) {
        tia tiaVar = this.p;
        bm6 bm6Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((l1b) obj).d();
        }
        arrayList.clear();
        bm6Var.setPivotX(bm.M(8.0f));
        bm6Var.setPivotY(bm6Var.getMeasuredHeight() - bm.M(8.0f));
        tiaVar.setPivotX(0.0f);
        tiaVar.setPivotY(0.0f);
        bm6Var.setScaleX(1.0f);
        bm6Var.setScaleY(1.0f);
        tiaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        l1b l1bVar = new l1b(bm6Var, l1b.q);
        l1bVar.m = xr1.n(0.25f, 750.0f, 1.0f);
        l1bVar.b(new sv3(this) {
            public final zia b;

            {
                this.b = this;
            }

            @Override
            public final void a(l1b l1bVar2, float f, float f2) {
                byte b = r2;
                zia ziaVar = this.b;
                switch (b) {
                    case 0:
                        ziaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        ziaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        l1b l1bVar2 = new l1b(bm6Var, l1b.r);
        l1bVar2.m = xr1.n(0.25f, 750.0f, 1.0f);
        boolean z = true;
        l1bVar2.b(new sv3(this) {
            public final zia b;

            {
                this.b = this;
            }

            @Override
            public final void a(l1b l1bVar22, float f, float f2) {
                byte b = r2;
                zia ziaVar = this.b;
                switch (b) {
                    case 0:
                        ziaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        ziaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        qv3 qv3Var = l1b.v;
        l1b l1bVar3 = new l1b(bm6Var, qv3Var);
        l1bVar3.m = xr1.n(0.0f, 750.0f, 1.0f);
        l1b l1bVar4 = new l1b(tiaVar, qv3Var);
        l1bVar4.m = xr1.n(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(l1bVar, l1bVar2, l1bVar3, l1bVar4));
        for (l1b l1bVar5 : l1bVarArr) {
            if (l1bVar5 != null) {
                arrayList3.add(l1bVar5);
            }
        }
        if (l1bVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((l1b) arrayList3.get(0)).a(new mx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            l1b l1bVar6 = (l1b) obj2;
            arrayList.add(l1bVar6);
            l1bVar6.a(new d31(this, l1bVar6, (byte) 5));
            l1bVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
