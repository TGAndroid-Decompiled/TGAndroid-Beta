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
public final class z02 {
    public final e a;
    public final TLRPC.Chat b;
    public final int c;
    public FrameLayout d;
    public w02 e;
    public LinearLayout f;
    public TextView g;
    public ImageView h;
    public x02 i;
    public TLRPC.ChatFull j;
    public int k;
    public int l = -1;
    public y02 m;

    public z02(e eVar, TLRPC.Chat chat) {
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
                    xi7 messagesController = eVar.getMessagesController();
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
            y02 y02Var = this.m;
            if (y02Var != null) {
                y02Var.e(z, z2);
            }
        }
    }

    public final FrameLayout b() {
        if (this.d == null) {
            e eVar = this.a;
            FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
            this.d = frameLayout;
            frameLayout.setBackground(nwb.M0(false));
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final z02 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    z02 z02Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = z02Var.a;
                            x02 x02Var = z02Var.i;
                            if (x02Var == null) {
                                x02Var = new x02(z02Var, eVar2, z02Var.b.id);
                                z02Var.i = x02Var;
                            }
                            eVar2.showDialog(x02Var);
                            return;
                        default:
                            z02Var.a.getMessagesController().S4(z02Var.k, z02Var.b.id);
                            z02Var.l = z02Var.k;
                            z02Var.a(false, true);
                            return;
                    }
                }
            });
            LinearLayout linearLayout = new LinearLayout(eVar.getParentActivity());
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            this.d.addView(this.f, k1f.d(-1, -1.0f, 48, 0.0f, 0.0f, 100.0f, 0.0f));
            w02 w02Var = new w02((byte) 0, eVar.getParentActivity(), false);
            this.e = w02Var;
            w02Var.setAvatarsTextSize(bm.M(18.0f));
            qd0 qd0Var = this.e.a;
            for (int i = 0; i < qd0Var.c.length; i++) {
                qd0Var.j(0, 0, null);
            }
            this.f.addView(this.e, k1f.d(-2, -1.0f, 48, 8.0f, 0.0f, 10.0f, 0.0f));
            TextView textView = new TextView(eVar.getParentActivity());
            this.g = textView;
            textView.setEllipsize(TextUtils.TruncateAt.END);
            this.g.setGravity(16);
            this.g.setSingleLine();
            this.g.setText((CharSequence) null);
            lxb.X(this.g, nwb.We, eVar.getResourceProvider());
            this.g.setTypeface(bm.o());
            this.f.addView(this.g, k1f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            this.h = new ImageView(eVar.getParentActivity());
            int i2 = nwb.x7;
            int themedColor = eVar.getThemedColor(i2);
            pg0 f0 = nwb.f0(436207615 & themedColor, 1, bm.M(14.0f));
            int i3 = themedColor >>> 24;
            ImageView imageView = this.h;
            if (i3 == 255) {
                lxb.R(imageView, f0, null, lxb.g(i2, 25), eVar.getResourceProvider());
            } else {
                imageView.setBackground(f0);
            }
            lxb.s(this.h, nwb.Ue, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.h.setContentDescription(kh6.M0(2131751999, null));
            this.h.setImageResource(2131231992);
            this.h.setScaleType(ImageView.ScaleType.CENTER);
            this.h.setOnClickListener(new View.OnClickListener(this) {
                public final z02 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    z02 z02Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = z02Var.a;
                            x02 x02Var = z02Var.i;
                            if (x02Var == null) {
                                x02Var = new x02(z02Var, eVar2, z02Var.b.id);
                                z02Var.i = x02Var;
                            }
                            eVar2.showDialog(x02Var);
                            return;
                        default:
                            z02Var.a.getMessagesController().S4(z02Var.k, z02Var.b.id);
                            z02Var.l = z02Var.k;
                            z02Var.a(false, true);
                            return;
                    }
                }
            });
            this.d.addView(this.h, k1f.d(36, -1.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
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
                this.g.setText(kh6.G(i, "JoinUsersRequests", new Object[0]));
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
