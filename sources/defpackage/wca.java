package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class wca extends fg9 {
    public final ArrayList c = new ArrayList();
    public final ada d;

    public wca(ada adaVar) {
        this.d = adaVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ada adaVar = this.d;
        zca zcaVar = adaVar.F;
        int i = 0;
        if (adaVar.R) {
            arrayList.add(new tca(0));
            arrayList.add(new tca(6));
        } else {
            arrayList.add(new tca(0));
            if (zcaVar != null) {
                oca ocaVar = zcaVar.s;
                boolean z = zcaVar.j;
                if (zcaVar.b() <= 0 && (z || (!zcaVar.e && !zcaVar.m))) {
                    if (!TextUtils.isEmpty(ocaVar.c)) {
                        arrayList.add(new tca(7));
                    } else if (z) {
                        arrayList.add(new tca(5));
                    } else if (zcaVar.a > 0) {
                        if (ocaVar.b) {
                            arrayList.add(new tca(8));
                        } else {
                            arrayList.add(new tca(10));
                        }
                    } else {
                        arrayList.add(new tca(5));
                    }
                }
            }
            if (zcaVar != null) {
                ArrayList arrayList2 = zcaVar.g;
                ArrayList arrayList3 = zcaVar.i;
                if (zcaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new tca((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new tca((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (zcaVar != null) {
                if (!zcaVar.e && !zcaVar.m) {
                    if (zcaVar.k) {
                        arrayList.add(new tca(11));
                    } else {
                        oca ocaVar2 = zcaVar.s;
                        if (zcaVar.b() < zcaVar.a && TextUtils.isEmpty(ocaVar2.c) && !ocaVar2.b) {
                            arrayList.add(new tca(12));
                        }
                    }
                } else if (zcaVar.b() <= 0) {
                    arrayList.add(new tca(6));
                } else {
                    arrayList.add(new tca(4));
                }
            }
        }
        arrayList.add(new tca(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((tca) this.c.get(i)).a;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        TLRPC.Peer peer;
        TLRPC.Message message;
        long j;
        TLRPC.Chat chat;
        TLRPC.User user;
        long j2;
        TL_stories.StoryItem storyItem;
        byte b;
        boolean z;
        boolean z2;
        String str;
        long j3;
        boolean z3;
        float f;
        byte b2;
        long j4;
        TL_stories.StoryItem storyItem2;
        byte b3;
        boolean z4;
        float f2;
        String str2;
        TLRPC.Message message2;
        if (hh9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                tca tcaVar = (tca) arrayList.get(i);
                ic9 ic9Var = (ic9) hh9Var.a;
                TL_stories.StoryView storyView = tcaVar.b;
                TL_stories.StoryReaction storyReaction = tcaVar.c;
                if (storyView != null) {
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        peer = storyView.peer_id;
                    } else if ((storyView instanceof TL_stories.TL_storyViewPublicForward) && (message2 = storyView.message) != null) {
                        peer = message2.peer_id;
                    } else {
                        peer = new TLRPC.TL_peerUser();
                        peer.user_id = storyView.user_id;
                    }
                } else if (storyReaction != null) {
                    peer = storyReaction.peer_id;
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicForward) && (message = storyReaction.message) != null) {
                        peer = message.peer_id;
                    }
                } else {
                    peer = null;
                }
                long n = si3.n(peer);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                ada adaVar = this.d;
                int i3 = adaVar.w;
                if (i2 >= 0) {
                    user = oj7.s1(i3).X1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = oj7.s1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = adaVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = ae9.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        ic9Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
                    } else {
                        f = 1.0f;
                        b2 = 11;
                        TLRPC.Reaction reaction2 = null;
                        TLRPC.User user2 = user;
                        if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                            TLRPC.Message message3 = storyView.message;
                            if (message3 != null) {
                                j4 = message3.date;
                            } else {
                                j4 = j3;
                            }
                            gda gdaVar = adaVar.E;
                            if (gdaVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = gdaVar.a;
                            }
                            ic9Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            ic9Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((tca) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    ic9Var.a = z4;
                    if (adaVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    ic9Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = ae9.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        ic9Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        ic9Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        gda gdaVar2 = adaVar.E;
                        if (gdaVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = gdaVar2.a;
                        }
                        ic9Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((tca) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    ic9Var.a = z;
                    ic9Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        int i2;
        id6 id6Var;
        ada adaVar = this.d;
        int i3 = adaVar.w;
        s83 s83Var = adaVar.s;
        switch (i) {
            case 0:
                id6Var = new uca(this, adaVar.getContext(), (byte) 0);
                break;
            case 1:
                kc7 kc7Var = ic9.I;
                id6Var = new vca(i3, s83Var, this, adaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                id6Var = new uca(this, adaVar.getContext(), (byte) 1);
                break;
            case 3:
                id6Var = new yn4(adaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                ro4 ro4Var = new ro4(adaVar.getContext(), s83Var);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(28);
                ro4Var.x = false;
                id6Var = ro4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (adaVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                u42 u42Var = new u42(i2, s83Var, this, adaVar.getContext());
                nza nzaVar = u42Var.d;
                if (i == 7) {
                    nzaVar.setVisibility(8);
                    u42Var.setSubtitle(ki6.M0(2131747813, null));
                } else if (i == 8) {
                    nzaVar.setVisibility(8);
                    u42Var.setSubtitle(ki6.M0(2131747868, null));
                } else if (i == 10) {
                    nzaVar.setVisibility(0);
                    nzaVar.setText(ki6.M0(2131745196, null));
                    u42Var.setSubtitle(ki6.M0(2131745198, null));
                } else if (adaVar.G.j) {
                    nzaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(ki6.M0(2131750830, null)));
                    boolean N3 = oj7.s1(i3).N3();
                    id6 id6Var2 = u42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) bm.Q2(ki6.M0(2131750829, null), -1, 0, new du9(adaVar, (byte) 28), null));
                        String M0 = ki6.M0(2131748728, null);
                        du9 du9Var = new du9(adaVar, (byte) 28);
                        ((LinearLayout.LayoutParams) id6Var2.getLayoutParams()).topMargin = bm.M(12.0f);
                        TextView textView = new TextView(u42Var.getContext());
                        textView.setText(M0);
                        int i4 = gyb.Bi;
                        cyb cybVar = u42Var.n;
                        izb.X(textView, i4, cybVar);
                        textView.setPadding(bm.M(45.0f), bm.M(12.0f), bm.M(45.0f), bm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 15.0f);
                        m09 m09Var = new m09(u42Var.getContext(), (byte) 13);
                        m09Var.setOnClickListener(new pra(du9Var, (byte) 13));
                        int M = bm.M(8.0f);
                        int i5 = gyb.xi;
                        int u0 = gyb.u0(i5, cybVar);
                        int o = hp2.o(gyb.u0(i4, cybVar), 30);
                        zv9 g0 = gyb.g0(M, M, M, M, u0, o, o);
                        ezb M2 = izb.M(i5);
                        ezb g = izb.g(i4, 30);
                        m09Var.setBackground(g0);
                        izb.j(m09Var, g0, M2, g, cybVar);
                        v9f.b(m09Var, 0.05f, 1.5f);
                        m09Var.addView(textView);
                        uyb uybVar = u42Var.a;
                        uybVar.setClipChildren(false);
                        uybVar.addView(m09Var, l3f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    id6Var2.setText(spannableStringBuilder);
                } else {
                    nzaVar.setVisibility(0);
                    if (adaVar.G.f) {
                        nzaVar.setText(ki6.M0(2131747821, null));
                        u42Var.setSubtitle(ki6.M0(2131747819, null));
                    } else {
                        nzaVar.setText(ki6.M0(2131747778, null));
                        u42Var.setSubtitle(ki6.M0(2131747777, null));
                    }
                }
                u42Var.e(false, false);
                id6Var = u42Var;
                break;
            case 6:
                ro4 ro4Var2 = new ro4(adaVar.getContext(), s83Var);
                ro4Var2.setIsSingleCell(true);
                ro4Var2.setIgnoreHeightCheck(true);
                ro4Var2.setItemsCount(20);
                ro4Var2.setViewType(28);
                ro4Var2.x = false;
                id6Var = ro4Var2;
                break;
            case 11:
            case 12:
                id6 id6Var3 = new id6(adaVar.getContext(), null);
                id6Var3.setTextSize(1, 13.0f);
                izb.X(id6Var3, gyb.s6, s83Var);
                izb.G(id6Var3, gyb.D6, s83Var);
                int M3 = bm.M(16.0f);
                int M4 = bm.M(21.0f);
                id6Var3.setPadding(M4, M3, M4, M3);
                id6Var3.setMaxLines(Integer.MAX_VALUE);
                id6Var3.setGravity(17);
                id6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    id6Var3.setText(bm.Q2(ki6.M0(2131744003, null), -1, 0, new du9(this, (byte) 27), null));
                } else {
                    id6Var3.setText(ki6.M0(2131745197, null));
                }
                id6Var3.setLayoutParams(new tg9(-1, -2));
                id6Var = id6Var3;
                break;
        }
        return new hh9(id6Var);
    }
}
