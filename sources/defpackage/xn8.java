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
public final class xn8 extends hc9 {
    public final Context r;
    public final bo8 s;

    public xn8(bo8 bo8Var, Context context) {
        this.s = bo8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        ao8 ao8Var = (ao8) this.s.s1.get(i - 1);
        int b = ao8Var.b() + 1;
        if (TextUtils.isEmpty(ao8Var.c) && !ao8Var.e) {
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
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((ao8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(vh3.n(((TLRPC.MessagePeerVote) ((ao8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((ao8) this.s.s1.get(i - 1)).b()) {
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
        bo8 bo8Var = this.s;
        TLRPC.Poll poll = bo8Var.o1;
        u87 u87Var = bo8Var.n1;
        if (view == null) {
            view = new wn8(this, this.r);
        }
        zn8 zn8Var = (zn8) view;
        if (i == 0) {
            zn8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        ao8 ao8Var = (ao8) bo8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, ao8Var.d) && ((yn8) bo8Var.r1.get(ao8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (u87Var != null && u87Var.L2 && (message = u87Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= u87Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) u87Var.k.translatedPoll.b.get(i2);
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
                zn8Var.a(str, arrayList, bo8Var.z0(ao8Var.d), ao8Var.a, ao8Var.a(), false);
                zn8Var.setTag(2131296587, ao8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, pd9 pd9Var) {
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
    public final void W(int i, int i2, pd9 pd9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        bo8 bo8Var = this.s;
        TLRPC.Poll poll = bo8Var.o1;
        ArrayList arrayList2 = bo8Var.s1;
        u87 u87Var = bo8Var.n1;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ao8 ao8Var = (ao8) arrayList2.get(i - 1);
                ((qqb) view).o(2131230874, qf6.G(ao8Var.a - ao8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        zn8 zn8Var = (zn8) view;
        ao8 ao8Var2 = (ao8) arrayList2.get(i - 1);
        ArrayList arrayList3 = ao8Var2.b;
        byte[] bArr = ao8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((yn8) bo8Var.r1.get(ao8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (u87Var != null && u87Var.L2 && (message = u87Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= u87Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) u87Var.k.translatedPoll.b.get(i4);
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
                zn8Var.a(str, arrayList, bo8Var.z0(bArr), ao8Var2.a, ao8Var2.a(), false);
                zn8Var.setTag(2131296587, ao8Var2);
                return;
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        qqb qqbVar;
        bo8 bo8Var = this.s;
        View view = bo8Var.t1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    qqb qqbVar2 = new qqb(23, context, true);
                    qqbVar2.setOffsetFromImage(65);
                    uub.h(wtb.h5, bo8Var.H0, qqbVar2);
                    qqbVar2.g(wtb.N6, wtb.q6);
                    qqbVar = qqbVar2;
                } else {
                    View wn8Var = new wn8(this, context);
                    wn8Var.setTag(-33024);
                    qqbVar = wn8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                qqbVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    qqbVar = view;
                }
            }
        } else {
            qqbVar = new PollVotesAlert$UserCell(bo8Var, context);
        }
        return new pd9(qqbVar);
    }

    @Override
    public final void y(pd9 pd9Var) {
        boolean z;
        if (pd9Var.f == 0) {
            int b = pd9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) pd9Var.a;
            bo8 bo8Var = this.s;
            ao8 ao8Var = (ao8) bo8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) ao8Var.b.get(Q);
            TLObject b2 = ah7.s1(bo8Var.a).b2(vh3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == ao8Var.b() - 1 && TextUtils.isEmpty(ao8Var.c) && !ao8Var.e) {
                z = false;
            } else {
                z = true;
            }
            bf0 bf0Var = pollVotesAlert$UserCell.a;
            ura uraVar = pollVotesAlert$UserCell.b;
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
            pollVotesAlert$UserCell.d.setText(qf6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(qf6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (b2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                uraVar.l("", false);
                bf0Var.setImageDrawable(null);
            } else {
                pc0 pc0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    pc0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        pc0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = mhc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = a10.f(uraVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = a10.f(uraVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                uraVar.l(pollVotesAlert$UserCell.r, false);
                v7b v7bVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = wtb.z9;
                bo8 bo8Var2 = pollVotesAlert$UserCell.F;
                dn dnVar = bo8.H1;
                uraVar.i(v7bVar.b(user3, chat3, wtb.v0(i2, bo8Var2.H0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    bf0Var.g(chat4, pc0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        bf0Var.g(user4, pc0Var);
                    } else {
                        bf0Var.setImageDrawable(pc0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.E;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(bf0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(uraVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, bo8.H1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
