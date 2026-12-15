package defpackage;

import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w02 {
    public final e a;
    public final TLRPC.Chat b;
    public final int c;
    public FrameLayout d;
    public t02 e;
    public LinearLayout f;
    public TextView g;
    public ImageView h;
    public u02 i;
    public TLRPC.ChatFull j;
    public int k;
    public int l = -1;
    public v02 m;

    public w02(e eVar, TLRPC.Chat chat) {
        this.a = eVar;
        this.b = chat;
        this.c = eVar.getCurrentAccount();
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        if (this.d.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                int i = this.l;
                e eVar = this.a;
                TLRPC.Chat chat = this.b;
                if (i == -1 && chat != null) {
                    mj7 messagesController = eVar.getMessagesController();
                    long j = chat.id;
                    i = messagesController.a4.getInt("chatPendingRequests" + j, 0);
                    this.l = i;
                }
                if (this.k != i) {
                    if (i != 0 && chat != null) {
                        eVar.getMessagesController().S4(0, chat.id);
                    }
                } else {
                    return;
                }
            }
            v02 v02Var = this.m;
            if (v02Var != null) {
                v02Var.d(z, z2);
            }
        }
    }

    public final FrameLayout b() {
        if (this.d == null) {
            e eVar = this.a;
            FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
            this.d = frameLayout;
            frameLayout.setBackground(eyb.K0(false));
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final w02 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    w02 w02Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = w02Var.a;
                            u02 u02Var = w02Var.i;
                            if (u02Var == null) {
                                u02Var = new u02(w02Var, eVar2, w02Var.b.id);
                                w02Var.i = u02Var;
                            }
                            eVar2.showDialog(u02Var);
                            return;
                        default:
                            w02Var.a.getMessagesController().S4(w02Var.k, w02Var.b.id);
                            w02Var.l = w02Var.k;
                            w02Var.a(false, true);
                            return;
                    }
                }
            });
            LinearLayout linearLayout = new LinearLayout(eVar.getParentActivity());
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            this.d.addView(this.f, j3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 100.0f, 0.0f));
            t02 t02Var = new t02((byte) 0, eVar.getParentActivity(), false);
            this.e = t02Var;
            t02Var.setAvatarsTextSize(bm.M(18.0f));
            rd0 rd0Var = this.e.a;
            for (int i = 0; i < rd0Var.c.length; i++) {
                rd0Var.j(0, 0, null);
            }
            this.f.addView(this.e, j3f.d(-2, -1.0f, 48, 8.0f, 0.0f, 10.0f, 0.0f));
            TextView textView = new TextView(eVar.getParentActivity());
            this.g = textView;
            textView.setEllipsize(TextUtils.TruncateAt.END);
            this.g.setGravity(16);
            this.g.setSingleLine();
            this.g.setText((CharSequence) null);
            gzb.X(this.g, eyb.Qe, eVar.getResourceProvider());
            this.g.setTypeface(bm.o());
            this.f.addView(this.g, j3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            this.h = new ImageView(eVar.getParentActivity());
            int i2 = eyb.r7;
            int themedColor = eVar.getThemedColor(i2);
            xv9 c0 = eyb.c0(436207615 & themedColor, 1, bm.M(14.0f));
            int i3 = themedColor >>> 24;
            ImageView imageView = this.h;
            if (i3 == 255) {
                gzb.R(imageView, c0, null, gzb.g(i2, 25), eVar.getResourceProvider());
            } else {
                imageView.setBackground(c0);
            }
            gzb.s(this.h, eyb.Oe, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.h.setContentDescription(ii6.M0(2131752000, null));
            this.h.setImageResource(2131231992);
            this.h.setScaleType(ImageView.ScaleType.CENTER);
            this.h.setOnClickListener(new View.OnClickListener(this) {
                public final w02 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    w02 w02Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = w02Var.a;
                            u02 u02Var = w02Var.i;
                            if (u02Var == null) {
                                u02Var = new u02(w02Var, eVar2, w02Var.b.id);
                                w02Var.i = u02Var;
                            }
                            eVar2.showDialog(u02Var);
                            return;
                        default:
                            w02Var.a.getMessagesController().S4(w02Var.k, w02Var.b.id);
                            w02Var.l = w02Var.k;
                            w02Var.a(false, true);
                            return;
                    }
                }
            });
            this.d.addView(this.h, j3f.d(36, -1.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
            TLRPC.ChatFull chatFull = this.j;
            if (chatFull != null) {
                c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        return this.d;
    }

    public final void c(int i, List list, boolean z) {
        if (this.d != null) {
            e eVar = this.a;
            if (i <= 0) {
                TLRPC.Chat chat = this.b;
                if (chat != null) {
                    eVar.getMessagesController().S4(0, chat.id);
                    this.l = 0;
                }
                a(false, z);
                this.k = 0;
            } else if (this.k != i) {
                this.k = i;
                this.g.setText(ii6.G(i, "JoinUsersRequests", new Object[0]));
                a(true, z);
                if (list != null && !list.isEmpty()) {
                    int min = Math.min(3, list.size());
                    for (int i2 = 0; i2 < min; i2++) {
                        TLRPC.User X1 = eVar.getMessagesController().X1((Long) list.get(i2));
                        if (X1 != null) {
                            this.e.b(i2, this.c, X1);
                        }
                    }
                    this.e.setCount(min);
                    this.e.a(true);
                }
            }
        }
    }
}
