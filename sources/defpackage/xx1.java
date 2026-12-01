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
public final class xx1 extends xca {
    public final ChatActivityEnterView H;

    public xx1(ChatActivityEnterView chatActivityEnterView, final Context context, final ov1 ov1Var, fg7 fg7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final he heVar, ysb ysbVar) {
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
        g56 g56Var = new g56((byte) 22, context, this);
        this.t = g56Var;
        g56Var.setLayoutParams(uxe.c(-2.0f, -2));
        setContentView(g56Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232586).mutate();
        aub.x(g56Var, mutate, ctb.G8, ysbVar, PorterDuff.Mode.MULTIPLY);
        g56Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        g56Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = gl.M(450.0f);
        if (ov1Var == null) {
            width = gl.q.x;
        } else {
            width = ov1Var.m1.getWidth();
        }
        int i = (int) (width * 0.75f);
        rca rcaVar = new rca(context, i, M);
        this.o = rcaVar;
        rcaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.p = textView;
        aub.X(textView, ctb.m5, ysbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ve6.M0(2131745320, null));
        textView.setTypeface(gl.o(), 1);
        int M2 = gl.M(18.0f);
        textView.setPadding(M2, gl.M(12.0f), M2, gl.M(12.0f));
        rcaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        tb9 tb9Var = new tb9(context, null);
        this.v = tb9Var;
        b86 b86Var = new b86();
        this.w = b86Var;
        tb9Var.setLayoutManager(b86Var);
        tb9Var.setAdapter(new sca(ysbVar, arrayList, fg7Var, i, peer));
        tb9Var.j(new tca(this));
        tb9Var.setOnItemClickListener(new hb9(arrayList, context, ov1Var, z, heVar) {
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
        tb9Var.setOverScrollMode(2);
        frameLayout.addView(tb9Var);
        View view = new View(context);
        this.u = view;
        Drawable drawable = context.getDrawable(2131231243);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, uxe.c(4.0f, -1));
        rcaVar.addView(frameLayout, uxe.c(-2.0f, -1));
        g56Var.addView(rcaVar);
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
            l(new tua[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((tua) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
