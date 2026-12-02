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
public abstract class yca extends m8 {
    public boolean A;
    public vca B;
    public vba C;
    public boolean D;
    public int E;
    public int F;
    public ArrayList G;
    public sca o;
    public TextView p;
    public boolean q;
    public TLRPC.Peer r;
    public TLRPC.TL_channels_sendAsPeers s;
    public f56 t;
    public View u;
    public ub9 v;
    public a86 w;
    public Boolean x;
    public boolean y;
    public ArrayList z;

    @Override
    public void dismiss() {
        if (this.A) {
            return;
        }
        vca vcaVar = this.B;
        if (vcaVar != null && vcaVar.getAlpha() == 1.0f) {
            this.B.animate().alpha(0.0f).setDuration(150L).setListener(new ki8(this, (WindowManager) this.B.getContext().getSystemService("window"), (byte) 16));
        }
        this.A = true;
        d(true);
    }

    public final void k(List list, Context context, ov1 ov1Var, he heVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.y) {
            if (tL_sendAsPeer.premium_required && !dgc.h(dgc.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.B == null) {
                    this.B = new vca(this, context);
                }
                vba vbaVar = this.C;
                if (vbaVar != null) {
                    gl.r(vbaVar);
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
                    vca vcaVar = this.B;
                    mv1 mv1Var = ov1Var.Da;
                    vba vbaVar2 = new vba(this, ov1Var, (byte) 3);
                    ?? t21Var = new t21(context, mv1Var);
                    Drawable drawable = context.getDrawable(2131232318);
                    ne0 ne0Var = t21Var.a;
                    ne0Var.setImageDrawable(drawable);
                    int themedColor = t21Var.getThemedColor(etb.yj);
                    t21Var.c = themedColor;
                    ne0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    t21Var.b.setText(gl.T2(ue6.M0(2131745370, null)));
                    f31 f31Var = new f31(mv1Var, context, true);
                    f31Var.e(ue6.M0(2131745369, null));
                    f31Var.b = vbaVar2;
                    t21Var.setButton(f31Var);
                    h31 f = h31.f(vcaVar, t21Var, 1500);
                    f.e.addCallback(new wca(this, f));
                    f.j();
                }
                vba vbaVar3 = new vba(this, windowManager, (byte) 4);
                this.C = vbaVar3;
                gl.e3(vbaVar3, 2500L);
                return;
            }
            this.y = true;
            ub9 ub9Var = this.v;
            xca xcaVar = (xca) view;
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
            chatActivityEnterView.I2(true);
            mz1 mz1Var = chatActivityEnterView.O3;
            if (mz1Var == null || !mz1Var.E0(bh3.n(peer))) {
                long j = chatActivityEnterView.F3;
                long n = bh3.n(peer);
                TLRPC.ChatFull N0 = fg7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = fg7Var.y1(n);
                    fg7Var.getMessagesStorage().P1(N0, false);
                    fg7Var.getNotificationCenter().k(or7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = fg7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = fg7Var.j1(n);
                fg7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new oa7(fg7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            wqa wqaVar = xcaVar.a;
            boolean isSelected = wqaVar.isSelected();
            wqaVar.getLocationInWindow(iArr);
            wqaVar.a(true, true);
            wqa wqaVar2 = new wqa(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = fg7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    wqaVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = fg7Var.X1(Long.valueOf(j4))) != null) {
                    wqaVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < ub9Var.getChildCount(); i3++) {
                View childAt = ub9Var.getChildAt(i3);
                if ((childAt instanceof xca) && childAt != xcaVar) {
                    ((xca) childAt).a.a(false, true);
                }
            }
            po1 po1Var = new po1(chatActivityEnterView, wqaVar2, iArr, xcaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            gl.e3(po1Var, j3);
        }
    }

    public final void l(uua... uuaVarArr) {
        sca scaVar = this.o;
        f56 f56Var = this.t;
        ArrayList arrayList = this.z;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((uua) obj).d();
        }
        arrayList.clear();
        f56Var.setPivotX(gl.M(8.0f));
        f56Var.setPivotY(f56Var.getMeasuredHeight() - gl.M(8.0f));
        scaVar.setPivotX(0.0f);
        scaVar.setPivotY(0.0f);
        f56Var.setScaleX(1.0f);
        f56Var.setScaleY(1.0f);
        scaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        uua uuaVar = new uua(f56Var, uua.q);
        uuaVar.m = pp1.j(0.25f, 750.0f, 1.0f);
        uuaVar.b(new yt3(this) {
            public final yca b;

            {
                this.b = this;
            }

            @Override
            public final void a(uua uuaVar2, float f, float f2) {
                byte b = r2;
                yca ycaVar = this.b;
                switch (b) {
                    case 0:
                        ycaVar.o.setScaleX(1.0f / f);
                        return;
                    default:
                        ycaVar.o.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        uua uuaVar2 = new uua(f56Var, uua.r);
        uuaVar2.m = pp1.j(0.25f, 750.0f, 1.0f);
        boolean z = true;
        uuaVar2.b(new yt3(this) {
            public final yca b;

            {
                this.b = this;
            }

            @Override
            public final void a(uua uuaVar22, float f, float f2) {
                byte b = r2;
                yca ycaVar = this.b;
                switch (b) {
                    case 0:
                        ycaVar.o.setScaleX(1.0f / f);
                        return;
                    default:
                        ycaVar.o.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        wt3 wt3Var = uua.v;
        uua uuaVar3 = new uua(f56Var, wt3Var);
        uuaVar3.m = pp1.j(0.0f, 750.0f, 1.0f);
        uua uuaVar4 = new uua(scaVar, wt3Var);
        uuaVar4.m = pp1.j(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(uuaVar, uuaVar2, uuaVar3, uuaVar4));
        for (uua uuaVar5 : uuaVarArr) {
            if (uuaVar5 != null) {
                arrayList3.add(uuaVar5);
            }
        }
        if (uuaVarArr.length <= 0) {
            z = false;
        }
        this.q = z;
        ((uua) arrayList3.get(0)).a(new tw0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            uua uuaVar6 = (uua) obj2;
            arrayList.add(uuaVar6);
            uuaVar6.a(new j21(this, uuaVar6, (byte) 5));
            uuaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.E = i2;
        this.F = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
