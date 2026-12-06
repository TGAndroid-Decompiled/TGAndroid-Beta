package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ze2 extends e implements ut7 {
    public k99 E;
    public final ArrayList F;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public ce9 f;
    public ye2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public k99 x;
    public k99 y;

    public ze2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.F = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    public final void a0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.F;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                k99 k99Var = (k99) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                k99Var.a(z2, z);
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
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals("👍") || tL_availableReaction.reaction.equals("👎")) {
                            this.d.add(tL_availableReaction.reaction);
                        }
                    }
                    if (this.d.isEmpty() && arrayList2.size() >= 2) {
                        this.d.add(((TLRPC.TL_availableReaction) arrayList2.get(0)).reaction);
                        this.d.add(((TLRPC.TL_availableReaction) arrayList2.get(1)).reaction);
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
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(fg6.M0(2131746062, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 26));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        vj5 vj5Var = new vj5(context);
        vj5Var.setText(fg6.M0(2131753744, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        k99 k99Var = new k99(context, null);
        this.x = k99Var;
        k99Var.c(fg6.M0(2131754276, null), false, true);
        k99 k99Var2 = new k99(context, null);
        this.y = k99Var2;
        k99Var2.c(fg6.M0(2131744965, null), false, true);
        k99 k99Var3 = new k99(context, null);
        this.E = k99Var3;
        k99Var3.c(fg6.M0(2131747854, null), false, false);
        this.r.addView(vj5Var, n0f.o(-1, -2));
        this.r.addView(this.x, n0f.o(-1, -2));
        this.r.addView(this.y, n0f.o(-1, -2));
        this.r.addView(this.E, n0f.o(-1, -2));
        ArrayList arrayList = this.F;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.E);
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
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.a0(1, true);
                                        return;
                                    default:
                                        ze2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.a0(1, true);
                                        return;
                                    default:
                                        ze2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.a0(1, true);
                                        return;
                                    default:
                                        ze2Var2.a0(0, true);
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
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.a0(1, true);
                                        return;
                                    default:
                                        ze2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.a0(1, true);
                                        return;
                                    default:
                                        ze2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.a0(1, true);
                                        return;
                                    default:
                                        ze2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.E.setOnClickListener(new View.OnClickListener(this) {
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
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.a0(1, true);
                                        return;
                                    default:
                                        ze2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.a0(1, true);
                                        return;
                                    default:
                                        ze2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ze2 ze2Var2 = ze2Var;
                                switch (b2) {
                                    case 0:
                                        ze2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ze2Var2.a0(1, true);
                                        return;
                                    default:
                                        ze2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        k99 k99Var4 = this.x;
        int i = svb.d6;
        int x0 = svb.x0(null, i, false);
        int i2 = svb.i6;
        qwb.R(k99Var4, svb.g0(x0, svb.x0(null, i2, false)), qwb.M(i), qwb.M(i2), null);
        qwb.R(this.y, svb.g0(svb.x0(null, i, false), svb.x0(null, i2, false)), qwb.M(i), qwb.M(i2), null);
        qwb.R(this.E, svb.g0(svb.x0(null, i, false), svb.x0(null, i2, false)), qwb.M(i), qwb.M(i2), null);
        a0(this.w, false);
        ce9 ce9Var = new ce9(context, null);
        this.f = ce9Var;
        ce9Var.setLayoutManager(new l96());
        ce9 ce9Var2 = this.f;
        ye2 ye2Var = new ye2(this, context);
        this.h = ye2Var;
        ce9Var2.setAdapter(ye2Var);
        this.f.setOnItemClickListener(new u(this, (byte) 11));
        frameLayout.addView(this.f, n0f.g());
        this.f.y1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == yt7.a5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == yt7.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                fp5 fp5Var = this.parentLayout;
                if (fp5Var != null && fp5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return r7f.a(new x10(this, (byte) 4), svb.d6, svb.G6, svb.z6, svb.i6, svb.a7, svb.B6, svb.p7, svb.f6, svb.g6, svb.O6, svb.P6, svb.Q6, svb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        qh7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.a = M0;
        if (M0 == null) {
            TLRPC.Chat Q = gk7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().b4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull F0 = gk7.a0(this.currentAccount).F0(this.c, se2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = F0;
                    if (F0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, yt7.a5);
        getNotificationCenter().b(this, yt7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qh7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        TLRPC.TL_messages_setChatAvailableReactions tL_messages_setChatAvailableReactions = new TLRPC.TL_messages_setChatAvailableReactions();
        long j = this.c;
        tL_messages_setChatAvailableReactions.peer = messagesController.j1(-j);
        if (i == 2) {
            tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsNone();
        } else if (i == 0) {
            tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsAll();
        } else {
            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = new TLRPC.TL_chatReactionsSome();
            tL_messages_setChatAvailableReactions.available_reactions = tL_chatReactionsSome;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = (String) arrayList.get(i2);
                tL_chatReactionsSome.reactions.add(tL_reactionEmoji);
            }
        }
        messagesController.getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new jd7(messagesController, j, tL_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, yt7.a5);
        getNotificationCenter().n(this, yt7.A1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
