package org.telegram.utils.twidget;
public final class g implements o5d, n5d {
    public final Object a;

    public g(Object obj) {
        this.a = obj;
    }

    @Override
    public final void a(byte[] bArr) {
        WidgetEngineBackend.k((WidgetEngineBackend) this.a, bArr);
    }

    @Override
    public final void mo20run() {
        WidgetEngineBackend.m((o5d) this.a);
    }
}
