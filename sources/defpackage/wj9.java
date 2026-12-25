package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getMessageReactionsList;
import org.telegram.tlgen.TLMethod_messages_getMessageReadParticipants;
public final class wj9 extends FrameLayout {
    public final nt4 a;
    public final TextView b;
    public final df0 c;
    public final ImageView d;
    public final yg0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final qh7 s;
    public int w;
    public my2 x;

    public wj9(Context context, int i, qh7 qh7Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = qh7Var;
        nt4 nt4Var = new nt4(context, null);
        this.a = nt4Var;
        nt4Var.e(d7c.A8, d7c.c6, -1);
        nt4Var.setViewType(13);
        nt4Var.setIsSingleCell(false);
        addView(nt4Var, eff.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        f8c.X(textView, d7c.y8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, eff.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        df0 df0Var = new df0(context, false);
        this.c = df0Var;
        df0Var.setStyle(11);
        df0Var.setAvatarsTextSize(cn.M(22.0f));
        addView(df0Var, eff.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, eff.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232338).mutate();
        f8c.x(this, mutate, d7c.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        addView(yg0Var, eff.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        df0Var.setAlpha(0.0f);
        setBackground(d7c.L0(false));
    }

    public final void a() {
        int i = this.f;
        cq7 w1 = cq7.w1(i);
        TLMethod_messages_getMessageReactionsList tLMethod_messages_getMessageReactionsList = new TLMethod_messages_getMessageReactionsList();
        qh7 qh7Var = this.s;
        tLMethod_messages_getMessageReactionsList.peer = w1.n1(qh7.E0(qh7Var.k));
        tLMethod_messages_getMessageReactionsList.id = qh7Var.i1();
        tLMethod_messages_getMessageReactionsList.limit = 3;
        tLMethod_messages_getMessageReactionsList.reaction = null;
        tLMethod_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getMessageReactionsList, new qk5(this, (byte) 23), 64);
    }

    public List<vj9> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        cq7 w1 = cq7.w1(i);
        qh7 qh7Var = this.s;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(qh7Var.y0()));
        TLRPC.ChatFull P0 = w1.P0(qh7Var.y0());
        if (O0 != null && qh7Var.a4() && qh7Var.B4() && !qh7Var.k3() && !qh7Var.z4() && !qh7Var.y4() && !qh7Var.k.media_unread && !qh7Var.R4() && ConnectionsManager.getInstance(i).getCurrentTime() - qh7Var.k.date < 604800 && ((fh2.n0(O0) || !fh2.T(O0)) && P0 != null && P0.participants_count <= cq7.w1(i).r4.c1.f() && !(qh7Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLMethod_messages_getMessageReadParticipants tLMethod_messages_getMessageReadParticipants = new TLMethod_messages_getMessageReadParticipants();
            tLMethod_messages_getMessageReadParticipants.msg_id = qh7Var.i1();
            tLMethod_messages_getMessageReadParticipants.peer = cq7.w1(i).n1(qh7.E0(qh7Var.k));
            TLRPC.Peer peer = qh7Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getMessageReadParticipants, new rl7(this, j, O0, (byte) 14), 64);
            return;
        }
        a();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = this.w;
        if (i3 > 0) {
            i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        nt4 nt4Var = this.a;
        if (nt4Var.getVisibility() == 0) {
            this.h = true;
            nt4Var.setVisibility(8);
            super.onMeasure(i, i2);
            nt4Var.getLayoutParams().width = getMeasuredWidth();
            nt4Var.setVisibility(0);
            this.h = false;
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setSeenCallback(my2 my2Var) {
        this.x = my2Var;
    }
}
