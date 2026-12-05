package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class wpa extends yqc {
    public final ypa h;

    public wpa(ypa ypaVar, mdb mdbVar, long j, int i) {
        super(i, j, mdbVar);
        this.h = ypaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        hna hnaVar;
        e97 messageObject;
        ypa ypaVar = this.h;
        bqa bqaVar = ypaVar.G;
        int i = 0;
        while (true) {
            xoa[] xoaVarArr = bqaVar.n0;
            if (i < xoaVarArr.length) {
                hna hnaVar2 = xoaVarArr[i].h;
                if (hnaVar2 != null && hnaVar2.getAdapter() == ypaVar) {
                    hnaVar = bqaVar.n0[i].h;
                    break;
                }
                i++;
            } else {
                hnaVar = null;
                break;
            }
        }
        if (hnaVar != null) {
            for (int i2 = 0; i2 < hnaVar.getChildCount(); i2++) {
                View childAt = hnaVar.getChildAt(i2);
                if ((childAt instanceof fqa) && (messageObject = ((fqa) childAt).getMessageObject()) != null && messageObject.x4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        fdb fdbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        fdbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                e97 e97Var = (e97) fdbVar.j.get(num);
                if (e97Var != null && (storyItem = e97Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                fdbVar.x();
            }
        }
        return true;
    }
}
