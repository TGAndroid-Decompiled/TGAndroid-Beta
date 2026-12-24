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
public final class xk9 extends FrameLayout {
    public final pt4 a;
    public final TextView b;
    public final df0 c;
    public final ImageView d;
    public final yg0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final fi7 s;
    public int w;
    public oy2 x;

    public xk9(Context context, int i, fi7 fi7Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = fi7Var;
        pt4 pt4Var = new pt4(context, null);
        this.a = pt4Var;
        pt4Var.e(l8c.A8, l8c.c6, -1);
        pt4Var.setViewType(13);
        pt4Var.setIsSingleCell(false);
        addView(pt4Var, mgf.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        n9c.X(textView, l8c.y8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, mgf.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        df0 df0Var = new df0(context, false);
        this.c = df0Var;
        df0Var.setStyle(11);
        df0Var.setAvatarsTextSize(cn.M(22.0f));
        addView(df0Var, mgf.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, mgf.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232338).mutate();
        n9c.x(this, mutate, l8c.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        addView(yg0Var, mgf.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        df0Var.setAlpha(0.0f);
        setBackground(l8c.L0(false));
    }

    public final void a() {
        int i = this.f;
        pq7 v1 = pq7.v1(i);
        TLMethod_messages_getMessageReactionsList tLMethod_messages_getMessageReactionsList = new TLMethod_messages_getMessageReactionsList();
        fi7 fi7Var = this.s;
        tLMethod_messages_getMessageReactionsList.peer = v1.m1(fi7.E0(fi7Var.k));
        tLMethod_messages_getMessageReactionsList.id = fi7Var.i1();
        tLMethod_messages_getMessageReactionsList.limit = 3;
        tLMethod_messages_getMessageReactionsList.reaction = null;
        tLMethod_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getMessageReactionsList, new uk5(this, (byte) 23), 64);
    }

    public List<wk9> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        pq7 v1 = pq7.v1(i);
        fi7 fi7Var = this.s;
        TLRPC.Chat N0 = v1.N0(Long.valueOf(fi7Var.y0()));
        TLRPC.ChatFull O0 = v1.O0(fi7Var.y0());
        if (N0 != null && fi7Var.a4() && fi7Var.B4() && !fi7Var.k3() && !fi7Var.z4() && !fi7Var.y4() && !fi7Var.k.media_unread && !fi7Var.R4() && ConnectionsManager.getInstance(i).getCurrentTime() - fi7Var.k.date < 604800 && ((hh2.n0(N0) || !hh2.T(N0)) && O0 != null && O0.participants_count <= pq7.v1(i).r4.c1.f() && !(fi7Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLMethod_messages_getMessageReadParticipants tLMethod_messages_getMessageReadParticipants = new TLMethod_messages_getMessageReadParticipants();
            tLMethod_messages_getMessageReadParticipants.msg_id = fi7Var.i1();
            tLMethod_messages_getMessageReadParticipants.peer = pq7.v1(i).m1(fi7.E0(fi7Var.k));
            TLRPC.Peer peer = fi7Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getMessageReadParticipants, new im7(this, j, N0, (byte) 14), 64);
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
        pt4 pt4Var = this.a;
        if (pt4Var.getVisibility() == 0) {
            this.h = true;
            pt4Var.setVisibility(8);
            super.onMeasure(i, i2);
            pt4Var.getLayoutParams().width = getMeasuredWidth();
            pt4Var.setVisibility(0);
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

    public void setSeenCallback(oy2 oy2Var) {
        this.x = oy2Var;
    }
}
