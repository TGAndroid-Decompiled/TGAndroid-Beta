package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class xna extends hoc {
    public final zna h;

    public xna(zna znaVar, abb abbVar, long j, int i) {
        super(i, j, abbVar);
        this.h = znaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        gla glaVar;
        z77 messageObject;
        zna znaVar = this.h;
        coa coaVar = znaVar.G;
        int i = 0;
        while (true) {
            wma[] wmaVarArr = coaVar.n0;
            if (i < wmaVarArr.length) {
                gla glaVar2 = wmaVarArr[i].h;
                if (glaVar2 != null && glaVar2.getAdapter() == znaVar) {
                    glaVar = coaVar.n0[i].h;
                    break;
                }
                i++;
            } else {
                glaVar = null;
                break;
            }
        }
        if (glaVar != null) {
            for (int i2 = 0; i2 < glaVar.getChildCount(); i2++) {
                View childAt = glaVar.getChildAt(i2);
                if ((childAt instanceof foa) && (messageObject = ((foa) childAt).getMessageObject()) != null && messageObject.w4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        tab tabVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        tabVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                z77 z77Var = (z77) tabVar.j.get(num);
                if (z77Var != null && (storyItem = z77Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                tabVar.x();
            }
        }
        return true;
    }
}
