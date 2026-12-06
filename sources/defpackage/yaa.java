package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class yaa extends be9 {
    public final ArrayList c = new ArrayList();
    public final cba d;

    public yaa(cba cbaVar) {
        this.d = cbaVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        cba cbaVar = this.d;
        bba bbaVar = cbaVar.F;
        int i = 0;
        if (cbaVar.R) {
            arrayList.add(new vaa(0));
            arrayList.add(new vaa(6));
        } else {
            arrayList.add(new vaa(0));
            if (bbaVar != null) {
                qaa qaaVar = bbaVar.s;
                boolean z = bbaVar.j;
                if (bbaVar.b() <= 0 && (z || (!bbaVar.e && !bbaVar.m))) {
                    if (!TextUtils.isEmpty(qaaVar.c)) {
                        arrayList.add(new vaa(7));
                    } else if (z) {
                        arrayList.add(new vaa(5));
                    } else if (bbaVar.a > 0) {
                        if (qaaVar.b) {
                            arrayList.add(new vaa(8));
                        } else {
                            arrayList.add(new vaa(10));
                        }
                    } else {
                        arrayList.add(new vaa(5));
                    }
                }
            }
            if (bbaVar != null) {
                ArrayList arrayList2 = bbaVar.g;
                ArrayList arrayList3 = bbaVar.i;
                if (bbaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new vaa((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new vaa((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (bbaVar != null) {
                if (!bbaVar.e && !bbaVar.m) {
                    if (bbaVar.k) {
                        arrayList.add(new vaa(11));
                    } else {
                        qaa qaaVar2 = bbaVar.s;
                        if (bbaVar.b() < bbaVar.a && TextUtils.isEmpty(qaaVar2.c) && !qaaVar2.b) {
                            arrayList.add(new vaa(12));
                        }
                    }
                } else if (bbaVar.b() <= 0) {
                    arrayList.add(new vaa(6));
                } else {
                    arrayList.add(new vaa(4));
                }
            }
        }
        arrayList.add(new vaa(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((vaa) this.c.get(i)).a;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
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
        if (ef9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                vaa vaaVar = (vaa) arrayList.get(i);
                fa9 fa9Var = (fa9) ef9Var.a;
                TL_stories.StoryView storyView = vaaVar.b;
                TL_stories.StoryReaction storyReaction = vaaVar.c;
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
                long n = ai3.n(peer);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                cba cbaVar = this.d;
                int i3 = cbaVar.w;
                if (i2 >= 0) {
                    user = qh7.s1(i3).X1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = qh7.s1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = cbaVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = wb9.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        fa9Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            jba jbaVar = cbaVar.E;
                            if (jbaVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = jbaVar.a;
                            }
                            fa9Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            fa9Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((vaa) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    fa9Var.a = z4;
                    if (cbaVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    fa9Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = wb9.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        fa9Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        fa9Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        jba jbaVar2 = cbaVar.E;
                        if (jbaVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = jbaVar2.a;
                        }
                        fa9Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((vaa) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    fa9Var.a = z;
                    fa9Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        int i2;
        db6 db6Var;
        cba cbaVar = this.d;
        int i3 = cbaVar.w;
        b83 b83Var = cbaVar.s;
        switch (i) {
            case 0:
                db6Var = new waa(this, cbaVar.getContext(), (byte) 0);
                break;
            case 1:
                qa7 qa7Var = fa9.I;
                db6Var = new xaa(i3, b83Var, this, cbaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                db6Var = new waa(this, cbaVar.getContext(), (byte) 1);
                break;
            case 3:
                db6Var = new en4(cbaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                wn4 wn4Var = new wn4(cbaVar.getContext(), b83Var);
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(28);
                wn4Var.x = false;
                db6Var = wn4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (cbaVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                u42 u42Var = new u42(i2, b83Var, this, cbaVar.getContext());
                hxa hxaVar = u42Var.d;
                if (i == 7) {
                    hxaVar.setVisibility(8);
                    u42Var.setSubtitle(fg6.M0(2131747846, null));
                } else if (i == 8) {
                    hxaVar.setVisibility(8);
                    u42Var.setSubtitle(fg6.M0(2131747901, null));
                } else if (i == 10) {
                    hxaVar.setVisibility(0);
                    hxaVar.setText(fg6.M0(2131745235, null));
                    u42Var.setSubtitle(fg6.M0(2131745237, null));
                } else if (cbaVar.G.j) {
                    hxaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ul.U2(fg6.M0(2131750829, null)));
                    boolean N3 = qh7.s1(i3).N3();
                    db6 db6Var2 = u42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) ul.P2(fg6.M0(2131750828, null), -1, 0, new lx9(cbaVar, (byte) 20), null));
                        String M0 = fg6.M0(2131748754, null);
                        lx9 lx9Var = new lx9(cbaVar, (byte) 20);
                        ((LinearLayout.LayoutParams) db6Var2.getLayoutParams()).topMargin = ul.M(12.0f);
                        TextView textView = new TextView(u42Var.getContext());
                        textView.setText(M0);
                        int i4 = svb.Hi;
                        nvb nvbVar = u42Var.n;
                        qwb.X(textView, i4, nvbVar);
                        textView.setPadding(ul.M(45.0f), ul.M(12.0f), ul.M(45.0f), ul.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(ul.o());
                        textView.setTextSize(1, 15.0f);
                        gy8 gy8Var = new gy8(u42Var.getContext(), (byte) 13);
                        gy8Var.setOnClickListener(new mya(lx9Var, (byte) 9));
                        int M = ul.M(8.0f);
                        int i5 = svb.Di;
                        int w0 = svb.w0(i5, nvbVar);
                        int o = qo2.o(svb.w0(i4, nvbVar), 30);
                        kg0 i0 = svb.i0(M, M, M, M, w0, o, o);
                        mwb M2 = qwb.M(i5);
                        mwb g = qwb.g(i4, 30);
                        gy8Var.setBackground(i0);
                        qwb.j(gy8Var, i0, M2, g, nvbVar);
                        b7f.b(gy8Var, 0.05f, 1.5f);
                        gy8Var.addView(textView);
                        gwb gwbVar = u42Var.a;
                        gwbVar.setClipChildren(false);
                        gwbVar.addView(gy8Var, n0f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    db6Var2.setText(spannableStringBuilder);
                } else {
                    hxaVar.setVisibility(0);
                    if (cbaVar.G.f) {
                        hxaVar.setText(fg6.M0(2131747854, null));
                        u42Var.setSubtitle(fg6.M0(2131747852, null));
                    } else {
                        hxaVar.setText(fg6.M0(2131747811, null));
                        u42Var.setSubtitle(fg6.M0(2131747810, null));
                    }
                }
                u42Var.e(false, false);
                db6Var = u42Var;
                break;
            case 6:
                wn4 wn4Var2 = new wn4(cbaVar.getContext(), b83Var);
                wn4Var2.setIsSingleCell(true);
                wn4Var2.setIgnoreHeightCheck(true);
                wn4Var2.setItemsCount(20);
                wn4Var2.setViewType(28);
                wn4Var2.x = false;
                db6Var = wn4Var2;
                break;
            case 11:
            case 12:
                db6 db6Var3 = new db6(cbaVar.getContext(), null);
                db6Var3.setTextSize(1, 13.0f);
                qwb.X(db6Var3, svb.y6, b83Var);
                qwb.G(db6Var3, svb.J6, b83Var);
                int M3 = ul.M(16.0f);
                int M4 = ul.M(21.0f);
                db6Var3.setPadding(M4, M3, M4, M3);
                db6Var3.setMaxLines(Integer.MAX_VALUE);
                db6Var3.setGravity(17);
                db6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    db6Var3.setText(ul.P2(fg6.M0(2131744042, null), -1, 0, new lx9(this, (byte) 19), null));
                } else {
                    db6Var3.setText(fg6.M0(2131745236, null));
                }
                db6Var3.setLayoutParams(new qe9(-1, -2));
                db6Var = db6Var3;
                break;
        }
        return new ef9(db6Var);
    }
}
