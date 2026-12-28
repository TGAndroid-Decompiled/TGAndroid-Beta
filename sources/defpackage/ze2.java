package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ze2 extends e implements uv7 {
    public wa9 H;
    public final ArrayList I;
    public tub a;
    public vub b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public kf9 f;
    public ye2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public wa9 x;
    public wa9 y;

    public ze2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.I = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ki6.M0(2131745951, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        zl5 zl5Var = new zl5(context);
        zl5Var.setText(ki6.M0(2131753713, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        wa9 wa9Var = new wa9(context, null);
        this.x = wa9Var;
        wa9Var.c(ki6.M0(2131754244, null), false, true);
        wa9 wa9Var2 = new wa9(context, null);
        this.y = wa9Var2;
        wa9Var2.c(ki6.M0(2131744819, null), false, true);
        wa9 wa9Var3 = new wa9(context, null);
        this.H = wa9Var3;
        wa9Var3.c(ki6.M0(2131747744, null), false, false);
        this.r.addView(zl5Var, nqh.o(-1, -2));
        this.r.addView(this.x, nqh.o(-1, -2));
        this.r.addView(this.y, nqh.o(-1, -2));
        this.r.addView(this.H, nqh.o(-1, -2));
        ArrayList arrayList = this.I;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.H);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final ze2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ze2 ze2Var = this.b;
                switch (b) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.i0(1, true);
                                        return;
                                    default:
                                        ze2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.i0(1, true);
                                        return;
                                    default:
                                        ze2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.i0(1, true);
                                        return;
                                    default:
                                        ze2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final ze2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ze2 ze2Var = this.b;
                switch (b) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.i0(1, true);
                                        return;
                                    default:
                                        ze2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.i0(1, true);
                                        return;
                                    default:
                                        ze2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.i0(1, true);
                                        return;
                                    default:
                                        ze2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final ze2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ze2 ze2Var = this.b;
                switch (b) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.i0(1, true);
                                        return;
                                    default:
                                        ze2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.i0(1, true);
                                        return;
                                    default:
                                        ze2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.i0(1, true);
                                        return;
                                    default:
                                        ze2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        wa9 wa9Var4 = this.x;
        int i = aje.X5;
        int v0 = aje.v0(null, i, false);
        int i2 = aje.c6;
        cke.R(wa9Var4, aje.e0(v0, aje.v0(null, i2, false)), cke.M(i), cke.M(i2), null);
        cke.R(this.y, aje.e0(aje.v0(null, i, false), aje.v0(null, i2, false)), cke.M(i), cke.M(i2), null);
        cke.R(this.H, aje.e0(aje.v0(null, i, false), aje.v0(null, i2, false)), cke.M(i), cke.M(i2), null);
        i0(this.w, false);
        kf9 kf9Var = new kf9(context, null);
        this.f = kf9Var;
        kf9Var.setLayoutManager(new tb6());
        kf9 kf9Var2 = this.f;
        ye2 ye2Var = new ye2((byte) 0, context, this);
        this.h = ye2Var;
        kf9Var2.setAdapter(ye2Var);
        this.f.setOnItemClickListener(new t(this, (byte) 12));
        frameLayout.addView(this.f, nqh.g());
        this.f.z1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == yv7.e5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == yv7.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                jr5 jr5Var = this.parentLayout;
                if (jr5Var != null && jr5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return sxh.a(new v20(this, (byte) 4), aje.X5, aje.A6, aje.t6, aje.c6, aje.U6, aje.v6, aje.j7, aje.Z5, aje.a6, aje.I6, aje.J6, aje.K6, aje.L6);
    }

    public final void i0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.I;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                wa9 wa9Var = (wa9) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                wa9Var.a(z2, z);
                i2++;
            }
            ArrayList arrayList2 = this.n;
            if (i == 1) {
                if (z) {
                    this.d.clear();
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        dqb dqbVar = (dqb) obj;
                        if (dqbVar.reaction.equals("👍") || dqbVar.reaction.equals("👎")) {
                            this.d.add(dqbVar.reaction);
                        }
                    }
                    if (this.d.isEmpty() && arrayList2.size() >= 2) {
                        this.d.add(((dqb) arrayList2.get(0)).reaction);
                        this.d.add(((dqb) arrayList2.get(1)).reaction);
                    }
                }
                ye2 ye2Var = this.h;
                if (ye2Var != null && z) {
                    ye2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                ye2 ye2Var2 = this.h;
                if (ye2Var2 != null && z) {
                    ye2Var2.q(2, arrayList2.size() + 1);
                }
            }
            ye2 ye2Var3 = this.h;
            if (ye2Var3 != null && z) {
                ye2Var3.g(1);
            }
            ye2 ye2Var4 = this.h;
            if (ye2Var4 != null && !z) {
                ye2Var4.f();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        gj7 messagesController = getMessagesController();
        long j = this.c;
        tub O0 = messagesController.O0(Long.valueOf(j));
        this.a = O0;
        if (O0 == null) {
            tub R = xl7.b0(this.currentAccount).R(j);
            this.a = R;
            if (R != null) {
                getMessagesController().h4(this.a, true);
                if (this.b == null) {
                    vub I0 = xl7.b0(this.currentAccount).I0(this.c, pe2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = I0;
                    if (I0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, yv7.e5);
        getNotificationCenter().b(this, yv7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gj7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        ?? tLMethod = new TLMethod();
        long j = this.c;
        tLMethod.peer = messagesController.n1(-j);
        if (i == 2) {
            tLMethod.available_reactions = new TLObject();
        } else if (i == 0) {
            tLMethod.available_reactions = new TLObject();
        } else {
            twb twbVar = new twb();
            tLMethod.available_reactions = twbVar;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = (String) arrayList.get(i2);
                twbVar.reactions.add(tL_reactionEmoji);
            }
        }
        messagesController.getConnectionsManager().sendRequest(tLMethod, new xe7(messagesController, j, (Object) tLMethod, (byte) 7));
        getNotificationCenter().n(this, yv7.e5);
        getNotificationCenter().n(this, yv7.A1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
