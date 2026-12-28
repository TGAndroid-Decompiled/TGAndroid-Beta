package defpackage;

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wq8 {
    public final TLRPC.TL_messageMediaPoll a;
    public final TLRPC.TL_inputMediaPoll b;
    public final long c;
    public final String d;
    public final ArrayList e;

    public wq8(up8 up8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, long j, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.c = j;
        this.d = str;
        this.e = arrayList;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        ojc ojcVar = new ojc();
        tL_inputMediaPoll.poll = ojcVar;
        ojc ojcVar2 = tL_messageMediaPoll.poll;
        ojcVar.id = ojcVar2.id;
        ojcVar.flags = ojcVar2.flags;
        ojcVar.closed = ojcVar2.closed;
        ojcVar.public_voters = ojcVar2.public_voters;
        ojcVar.multiple_choice = ojcVar2.multiple_choice;
        ojcVar.open_answers = ojcVar2.open_answers;
        ojcVar.revoting_disabled = ojcVar2.revoting_disabled;
        ojcVar.shuffle_answers = ojcVar2.shuffle_answers;
        ojcVar.subscribers_only = ojcVar2.subscribers_only;
        ojcVar.countries_iso2 = ojcVar2.countries_iso2;
        ojcVar.hide_results_until_close = ojcVar2.hide_results_until_close;
        ojcVar.creator = ojcVar2.creator;
        ojcVar.quiz = ojcVar2.quiz;
        ojcVar.answers = new ArrayList<>(tL_messageMediaPoll.poll.answers);
        ArrayList<TLRPC.PollAnswer> arrayList3 = tL_messageMediaPoll.poll.answers;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            TLRPC.PollAnswer pollAnswer = arrayList3.get(i);
            i++;
            new TLRPC.TL_inputPollAnswer().text = pollAnswer.text;
        }
        ojc ojcVar3 = tL_inputMediaPoll.poll;
        ojc ojcVar4 = tL_messageMediaPoll.poll;
        ojcVar3.question = ojcVar4.question;
        ojcVar3.close_period = ojcVar4.close_period;
        ojcVar3.close_date = ojcVar4.close_date;
        ojcVar3.hash = ojcVar4.hash;
        rjc rjcVar = tL_messageMediaPoll.results;
        if (rjcVar != null && !TextUtils.isEmpty(rjcVar.solution)) {
            rjc rjcVar2 = tL_messageMediaPoll.results;
            tL_inputMediaPoll.solution = rjcVar2.solution;
            tL_inputMediaPoll.solution_entities = rjcVar2.solution_entities;
            tL_inputMediaPoll.flags |= 2;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            tL_inputMediaPoll.correct_answers = new ArrayList<>(arrayList2);
            tL_inputMediaPoll.flags |= 1;
        }
        if (up8Var != null) {
            SparseArray sparseArray = up8Var.a;
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int keyAt = sparseArray.keyAt(i2);
                lp8 lp8Var = (lp8) sparseArray.valueAt(i2);
                if (lp8Var instanceof qp8) {
                    TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                    tL_inputMediaWebPage.url = ((qp8) lp8Var).b;
                    tL_inputMediaWebPage.optional = true;
                    up8.k(tL_inputMediaPoll, keyAt, tL_inputMediaWebPage);
                } else if (lp8Var instanceof sp8) {
                    up8.k(tL_inputMediaPoll, keyAt, goe.h(((sp8) lp8Var).b));
                } else if (lp8Var instanceof vp8) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    i3c i3cVar = new i3c((byte) 0);
                    TLRPC.Document document = ((vp8) lp8Var).b;
                    i3cVar.id = document.id;
                    i3cVar.access_hash = document.access_hash;
                    i3cVar.file_reference = document.file_reference;
                    tL_inputMediaDocument.id = i3cVar;
                    up8.k(tL_inputMediaPoll, keyAt, tL_inputMediaDocument);
                }
            }
            int size3 = sparseArray.size();
            for (int i3 = 0; i3 < size3; i3++) {
                int keyAt2 = sparseArray.keyAt(i3);
                lp8 lp8Var2 = (lp8) sparseArray.valueAt(i3);
                if (lp8Var2 instanceof qp8) {
                    TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                    j2d j2dVar = new j2d();
                    tL_messageMediaWebPage.webpage = j2dVar;
                    String str2 = ((qp8) lp8Var2).b;
                    j2dVar.display_url = str2;
                    j2dVar.url = str2;
                    up8.l(tL_messageMediaPoll, keyAt2, tL_messageMediaWebPage);
                } else if (lp8Var2 instanceof sp8) {
                    up8.l(tL_messageMediaPoll, keyAt2, ((sp8) lp8Var2).b);
                } else if (lp8Var2 instanceof vp8) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_messageMediaDocument.document = ((vp8) lp8Var2).b;
                    up8.l(tL_messageMediaPoll, keyAt2, tL_messageMediaDocument);
                }
            }
        }
        this.a = tL_messageMediaPoll;
        this.b = tL_inputMediaPoll;
    }
}
