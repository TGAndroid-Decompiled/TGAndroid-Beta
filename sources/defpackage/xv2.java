package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.a;
public final class xv2 implements RemoteViewsService.RemoteViewsFactory {
    public ArrayList a;
    public Context b;
    public int c;
    public l5 d;
    public Paint e;
    public RectF f;
    public bm6 g;
    public boolean h;

    @Override
    public final int getCount() {
        if (this.h) {
            return 1;
        }
        return ((int) Math.ceil(this.a.size() / 2.0f)) + 1;
    }

    @Override
    public final long getItemId(int i) {
        return i;
    }

    @Override
    public final RemoteViews getLoadingView() {
        return null;
    }

    @Override
    public final android.widget.RemoteViews getViewAt(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv2.getViewAt(int):android.widget.RemoteViews");
    }

    @Override
    public final int getViewTypeCount() {
        return 2;
    }

    @Override
    public final boolean hasStableIds() {
        return true;
    }

    @Override
    public final void onCreate() {
        a.v();
    }

    @Override
    public final void onDataSetChanged() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        l5 l5Var = this.d;
        if (l5Var != null) {
            int i = l5Var.a;
            if (zhf.h(i).o()) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                bm6 bm6Var = new bm6();
                wi7 c0 = wi7.c0(i);
                int i2 = this.c;
                bm6 bm6Var2 = this.g;
                CountDownLatch countDownLatch = new CountDownLatch(1);
                c0.a.b(new ei7(c0, i2, arrayList, 1, bm6Var2, bm6Var, arrayList3, arrayList2, countDownLatch));
                try {
                    countDownLatch.await();
                } catch (Exception e) {
                    c0.p(e, true);
                }
                gg7.w1(i).o4(arrayList2, true);
                gg7.w1(i).h4(arrayList3, true);
            }
        }
    }

    @Override
    public final void onDestroy() {
    }
}
