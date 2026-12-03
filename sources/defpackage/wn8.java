package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
public final class wn8 extends gc9 {
    public final Context r;
    public final ao8 s;

    public wn8(ao8 ao8Var, Context context) {
        this.s = ao8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        zn8 zn8Var = (zn8) this.s.s1.get(i - 1);
        int b = zn8Var.b() + 1;
        if (TextUtils.isEmpty(zn8Var.c) && !zn8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override
    public final Object O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.s.s1;
        if (i == 0) {
            return 293145;
        }
        int i4 = i - 1;
        if (i2 == 0) {
            return -928312;
        }
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((zn8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(uh3.n(((TLRPC.MessagePeerVote) ((zn8) arrayList.get(i4)).b.get(i3)).peer))));
        }
        return -182734;
    }

    @Override
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 0) {
            return 2;
        }
        if (i2 - 1 < ((zn8) this.s.s1.get(i - 1)).b()) {
            return 0;
        }
        return 3;
    }

    @Override
    public final int R() {
        return this.s.s1.size() + 1;
    }

    @Override
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        ao8 ao8Var = this.s;
        TLRPC.Poll poll = ao8Var.o1;
        s87 s87Var = ao8Var.n1;
        if (view == null) {
            view = new vn8(this, this.r);
        }
        yn8 yn8Var = (yn8) view;
        if (i == 0) {
            yn8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        zn8 zn8Var = (zn8) ao8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, zn8Var.d) && ((xn8) ao8Var.r1.get(zn8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (s87Var != null && s87Var.L2 && (message = s87Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= s87Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) s87Var.k.translatedPoll.b.get(i2);
                        if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                            tL_textWithEntities = pollAnswer2.text;
                            break;
                        }
                        i2++;
                    }
                }
                if (tL_textWithEntities == null) {
                    str = "";
                    arrayList = null;
                } else {
                    String str2 = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                    str = str2;
                }
                yn8Var.a(str, arrayList, ao8Var.z0(zn8Var.d), zn8Var.a, zn8Var.a(), false);
                yn8Var.setTag(2131296587, zn8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, od9 od9Var) {
        if (i != 0 && i2 != 0) {
            ArrayList arrayList = this.s.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, od9 od9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        ao8 ao8Var = this.s;
        TLRPC.Poll poll = ao8Var.o1;
        ArrayList arrayList2 = ao8Var.s1;
        s87 s87Var = ao8Var.n1;
        int i3 = od9Var.f;
        View view = od9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                zn8 zn8Var = (zn8) arrayList2.get(i - 1);
                ((pqb) view).o(2131230874, of6.G(zn8Var.a - zn8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        yn8 yn8Var = (yn8) view;
        zn8 zn8Var2 = (zn8) arrayList2.get(i - 1);
        ArrayList arrayList3 = zn8Var2.b;
        byte[] bArr = zn8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((xn8) ao8Var.r1.get(zn8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (s87Var != null && s87Var.L2 && (message = s87Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= s87Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) s87Var.k.translatedPoll.b.get(i4);
                        if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                            tL_textWithEntities = pollAnswer2.text;
                            break;
                        }
                        i4++;
                    }
                }
                if (tL_textWithEntities == null) {
                    str = "";
                    arrayList = null;
                } else {
                    String str2 = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                    str = str2;
                }
                yn8Var.a(str, arrayList, ao8Var.z0(bArr), zn8Var2.a, zn8Var2.a(), false);
                yn8Var.setTag(2131296587, zn8Var2);
                return;
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        pqb pqbVar;
        ao8 ao8Var = this.s;
        View view = ao8Var.t1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    pqb pqbVar2 = new pqb(23, context, true);
                    pqbVar2.setOffsetFromImage(65);
                    uub.h(wtb.h5, ao8Var.H0, pqbVar2);
                    pqbVar2.g(wtb.N6, wtb.q6);
                    pqbVar = pqbVar2;
                } else {
                    View vn8Var = new vn8(this, context);
                    vn8Var.setTag(-33024);
                    pqbVar = vn8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                pqbVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    pqbVar = view;
                }
            }
        } else {
            pqbVar = new PollVotesAlert$UserCell(ao8Var, context);
        }
        return new od9(pqbVar);
    }

    @Override
    public final void y(od9 od9Var) {
        boolean z;
        if (od9Var.f == 0) {
            int b = od9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) od9Var.a;
            ao8 ao8Var = this.s;
            zn8 zn8Var = (zn8) ao8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) zn8Var.b.get(Q);
            TLObject b2 = yg7.s1(ao8Var.a).b2(uh3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == zn8Var.b() - 1 && TextUtils.isEmpty(zn8Var.c) && !zn8Var.e) {
                z = false;
            } else {
                z = true;
            }
            af0 af0Var = pollVotesAlert$UserCell.a;
            tra traVar = pollVotesAlert$UserCell.b;
            if (b2 instanceof TLRPC.User) {
                pollVotesAlert$UserCell.h = (TLRPC.User) b2;
                pollVotesAlert$UserCell.n = null;
            } else if (b2 instanceof TLRPC.Chat) {
                pollVotesAlert$UserCell.n = (TLRPC.Chat) b2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(of6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(of6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (b2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                traVar.l("", false);
                af0Var.setImageDrawable(null);
            } else {
                oc0 oc0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    oc0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        oc0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = lhc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = z00.f(traVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = z00.f(traVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                traVar.l(pollVotesAlert$UserCell.r, false);
                u7b u7bVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = wtb.z9;
                ao8 ao8Var2 = pollVotesAlert$UserCell.F;
                cn cnVar = ao8.H1;
                traVar.i(u7bVar.b(user3, chat3, wtb.v0(i2, ao8Var2.H0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    af0Var.g(chat4, oc0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        af0Var.g(user4, oc0Var);
                    } else {
                        af0Var.setImageDrawable(oc0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.E;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(af0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(traVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, ao8.H1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
