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
public final class xx1 extends uca {
    public final ChatActivityEnterView H;

    public xx1(ChatActivityEnterView chatActivityEnterView, final Context context, final ov1 ov1Var, fg7 fg7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final he heVar, vsb vsbVar) {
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
        f56Var.setLayoutParams(rxe.c(-2.0f, -2));
        setContentView(f56Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232586).mutate();
        xtb.x(f56Var, mutate, zsb.G8, vsbVar, PorterDuff.Mode.MULTIPLY);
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
        oca ocaVar = new oca(context, i, M);
        this.o = ocaVar;
        ocaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.p = textView;
        xtb.X(textView, zsb.m5, vsbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ue6.M0(2131745320, null));
        textView.setTypeface(gl.o(), 1);
        int M2 = gl.M(18.0f);
        textView.setPadding(M2, gl.M(12.0f), M2, gl.M(12.0f));
        ocaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        qb9 qb9Var = new qb9(context, null);
        this.v = qb9Var;
        a86 a86Var = new a86();
        this.w = a86Var;
        qb9Var.setLayoutManager(a86Var);
        qb9Var.setAdapter(new pca(vsbVar, arrayList, fg7Var, i, peer));
        qb9Var.j(new qca(this));
        qb9Var.setOnItemClickListener(new eb9(arrayList, context, ov1Var, z, heVar) {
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
        qb9Var.setOverScrollMode(2);
        frameLayout.addView(qb9Var);
        View view = new View(context);
        this.u = view;
        Drawable drawable = context.getDrawable(2131231243);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, rxe.c(4.0f, -1));
        ocaVar.addView(frameLayout, rxe.c(-2.0f, -1));
        f56Var.addView(ocaVar);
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
            l(new qua[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qua) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
