package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zb7 extends FrameLayout implements fwb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final rd0 d;
    public final qua e;
    public final int f;
    public final boolean h;
    public final bo4 n;
    public boolean r;
    public dxb s;
    public int w;

    public zb7(Context context, int i, pa7 pa7Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!pa7Var.h4() && !pa7.R4(pa7Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        bo4 bo4Var = new bo4(context, null);
        this.n = bo4Var;
        bo4Var.e(nwb.G8, nwb.i6, -1);
        bo4Var.setViewType(13);
        bo4Var.setIsSingleCell(false);
        addView(bo4Var, k1f.c(-1.0f, -2));
        qua quaVar = new qua(context);
        this.e = quaVar;
        quaVar.setTextSize(16);
        quaVar.setEllipsizeByGradient(true);
        quaVar.setRightPadding(bm.M(62.0f));
        addView(quaVar, k1f.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        rd0 rd0Var = new rd0(context, false);
        this.d = rd0Var;
        rd0Var.setStyle(11);
        rd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(rd0Var, k1f.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        lxb.W(quaVar, nwb.E8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = pa7Var.f1();
        tL_messages_getMessageReadParticipants.peer = xi7.s1(i).j1(pa7.B0(pa7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, k1f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232308;
        } else {
            i2 = 2131232366;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        lxb.x(this, mutate, nwb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        rd0Var.setAlpha(0.0f);
        quaVar.setAlpha(0.0f);
        TLRPC.Peer peer = pa7Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new ah(this, j, i, chat));
        int x0 = nwb.x0(null, nwb.I5, false);
        this.w = x0;
        setBackground(nwb.Y(x0, 6, 0));
        setEnabled(false);
    }

    public final hf9 a() {
        dxb dxbVar = this.s;
        if (dxbVar != null) {
            return dxbVar;
        }
        dxb dxbVar2 = new dxb(getContext(), null, (byte) 9);
        this.s = dxbVar2;
        getContext();
        dxbVar2.setLayoutManager(new ra6());
        this.s.i(new js(this, (byte) 6));
        this.s.setAdapter(new wy0(this, (byte) 5));
        return this.s;
    }

    public final void b() {
        boolean z;
        rd0 rd0Var;
        String str;
        ArrayList arrayList = this.c;
        if (arrayList.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        setEnabled(z);
        int i = 0;
        while (true) {
            rd0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                rd0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                rd0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            rd0Var.setTranslationX(bm.M(24.0f));
        } else if (arrayList.size() == 2) {
            rd0Var.setTranslationX(bm.M(12.0f));
        } else {
            rd0Var.setTranslationX(0.0f);
        }
        int M = bm.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        qua quaVar = this.e;
        quaVar.setRightPadding(M);
        rd0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            quaVar.l(sx2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            quaVar.l(kh6.M0(2131747794, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            quaVar.l(kh6.G(arrayList2.size(), str, new Object[0]), false);
        }
        quaVar.animate().alpha(1.0f).setDuration(220L).start();
        rd0Var.animate().alpha(1.0f).setDuration(220L).start();
        bo4 bo4Var = this.n;
        bo4Var.animate().alpha(0.0f).setDuration(220L).setListener(new si4(bo4Var)).start();
        dxb dxbVar = this.s;
        if (dxbVar != null) {
            dxbVar.getAdapter();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        boolean z = true;
        this.r = true;
        bo4 bo4Var = this.n;
        if (bo4Var.getVisibility() != 0) {
            z = false;
        }
        qua quaVar = this.e;
        quaVar.setVisibility(8);
        if (z) {
            bo4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            bo4Var.getLayoutParams().width = getMeasuredWidth();
            bo4Var.setVisibility(0);
        }
        quaVar.setVisibility(0);
        quaVar.getLayoutParams().width = getMeasuredWidth() - bm.M(40.0f);
        this.r = false;
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.r) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void updateColors() {
        try {
            int x0 = nwb.x0(null, nwb.I5, false);
            if (getBackground() != null && x0 != this.w) {
                this.w = x0;
                nwb.H1(getBackground(), x0, true);
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
