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
public final class y12 {
    public final e a;
    public final TLRPC.Chat b;
    public final int c;
    public FrameLayout d;
    public v12 e;
    public LinearLayout f;
    public TextView g;
    public ImageView h;
    public w12 i;
    public TLRPC.ChatFull j;
    public int k;
    public int l = -1;
    public x12 m;

    public y12(e eVar, TLRPC.Chat chat) {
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
                    ep7 messagesController = eVar.getMessagesController();
                    long j = chat.id;
                    i = messagesController.d4.getInt("chatPendingRequests" + j, 0);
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
            x12 x12Var = this.m;
            if (x12Var != null) {
                x12Var.g(z, z2);
            }
        }
    }

    public final FrameLayout b() {
        if (this.d == null) {
            e eVar = this.a;
            FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
            this.d = frameLayout;
            frameLayout.setBackground(j6c.K0(false));
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final y12 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    y12 y12Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = y12Var.a;
                            w12 w12Var = y12Var.i;
                            if (w12Var == null) {
                                w12Var = new w12(y12Var, eVar2, y12Var.b.id);
                                y12Var.i = w12Var;
                            }
                            eVar2.showDialog(w12Var);
                            return;
                        default:
                            y12Var.a.getMessagesController().S4(y12Var.k, y12Var.b.id);
                            y12Var.l = y12Var.k;
                            y12Var.a(false, true);
                            return;
                    }
                }
            });
            LinearLayout linearLayout = new LinearLayout(eVar.getParentActivity());
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            this.d.addView(this.f, zdf.d(-1, -1.0f, 48, 0.0f, 0.0f, 100.0f, 0.0f));
            v12 v12Var = new v12((byte) 0, eVar.getParentActivity(), false);
            this.e = v12Var;
            v12Var.setAvatarsTextSize(cm.M(18.0f));
            ce0 ce0Var = this.e.a;
            for (int i = 0; i < ce0Var.c.length; i++) {
                ce0Var.j(0, 0, null);
            }
            this.f.addView(this.e, zdf.d(-2, -1.0f, 48, 8.0f, 0.0f, 10.0f, 0.0f));
            TextView textView = new TextView(eVar.getParentActivity());
            this.g = textView;
            textView.setEllipsize(TextUtils.TruncateAt.END);
            this.g.setGravity(16);
            this.g.setSingleLine();
            this.g.setText((CharSequence) null);
            m7c.X(this.g, j6c.Qe, eVar.getResourceProvider());
            this.g.setTypeface(cm.o());
            this.f.addView(this.g, zdf.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            this.h = new ImageView(eVar.getParentActivity());
            int i2 = j6c.r7;
            int themedColor = eVar.getThemedColor(i2);
            w2a c0 = j6c.c0(436207615 & themedColor, 1, cm.M(14.0f));
            int i3 = themedColor >>> 24;
            ImageView imageView = this.h;
            if (i3 == 255) {
                m7c.R(imageView, c0, null, m7c.g(i2, 25), eVar.getResourceProvider());
            } else {
                imageView.setBackground(c0);
            }
            m7c.s(this.h, j6c.Oe, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.h.setContentDescription(on6.M0(2131752000, null));
            this.h.setImageResource(2131231996);
            this.h.setScaleType(ImageView.ScaleType.CENTER);
            this.h.setOnClickListener(new View.OnClickListener(this) {
                public final y12 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    y12 y12Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = y12Var.a;
                            w12 w12Var = y12Var.i;
                            if (w12Var == null) {
                                w12Var = new w12(y12Var, eVar2, y12Var.b.id);
                                y12Var.i = w12Var;
                            }
                            eVar2.showDialog(w12Var);
                            return;
                        default:
                            y12Var.a.getMessagesController().S4(y12Var.k, y12Var.b.id);
                            y12Var.l = y12Var.k;
                            y12Var.a(false, true);
                            return;
                    }
                }
            });
            this.d.addView(this.h, zdf.d(36, -1.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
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
                this.g.setText(on6.G(i, "JoinUsersRequests", new Object[0]));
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
