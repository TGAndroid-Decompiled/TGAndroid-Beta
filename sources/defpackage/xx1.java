package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xx1 extends yca {
    public final ChatActivityEnterView H;

    public xx1(ChatActivityEnterView chatActivityEnterView, final Context context, final ov1 ov1Var, fg7 fg7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final he heVar, atb atbVar) {
        super(context);
        int width;
        this.H = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new on((int[]) null);
        e();
        this.z = new ArrayList();
        this.G = new ArrayList();
        this.r = peer;
        this.s = tL_channels_sendAsPeers;
        f56 f56Var = new f56((byte) 22, context, this);
        this.t = f56Var;
        f56Var.setLayoutParams(vxe.c(-2.0f, -2));
        setContentView(f56Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232587).mutate();
        cub.x(f56Var, mutate, etb.G8, atbVar, PorterDuff.Mode.MULTIPLY);
        f56Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        f56Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = gl.M(450.0f);
        if (ov1Var == null) {
            width = gl.q.x;
        } else {
            width = ov1Var.m1.getWidth();
        }
        int i = (int) (width * 0.75f);
        sca scaVar = new sca(context, i, M);
        this.o = scaVar;
        scaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.p = textView;
        cub.X(textView, etb.m5, atbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ue6.M0(2131745315, null));
        textView.setTypeface(gl.o(), 1);
        int M2 = gl.M(18.0f);
        textView.setPadding(M2, gl.M(12.0f), M2, gl.M(12.0f));
        scaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        ub9 ub9Var = new ub9(context, null);
        this.v = ub9Var;
        a86 a86Var = new a86();
        this.w = a86Var;
        ub9Var.setLayoutManager(a86Var);
        ub9Var.setAdapter(new tca(atbVar, arrayList, fg7Var, i, peer));
        ub9Var.j(new uca(this));
        ub9Var.setOnItemClickListener(new ib9(arrayList, context, ov1Var, z, heVar) {
            public final List b;
            public final Context c;
            public final ov1 d;
            public final he e;

            {
                this.e = heVar;
            }

            @Override
            public final void c(int i2, View view) {
                xx1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        ub9Var.setOverScrollMode(2);
        frameLayout.addView(ub9Var);
        View view = new View(context);
        this.u = view;
        Drawable drawable = context.getDrawable(2131231243);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, vxe.c(4.0f, -1));
        scaVar.addView(frameLayout, vxe.c(-2.0f, -1));
        f56Var.addView(scaVar);
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.z;
        ChatActivityEnterView chatActivityEnterView = this.H;
        if (chatActivityEnterView.r0 != this) {
            super.dismiss();
            return;
        }
        chatActivityEnterView.r0 = null;
        int i = 0;
        if (!this.q) {
            l(new uua[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((uua) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
