package org.apache.olingo.odata2.core.rt;

import java.io.InputStream;
import java.util.Locale;
import org.apache.olingo.odata2.api.ODataService;
import org.apache.olingo.odata2.api.batch.BatchResponsePart;
import org.apache.olingo.odata2.api.client.batch.BatchChangeSet;
import org.apache.olingo.odata2.api.client.batch.BatchChangeSetPart;
import org.apache.olingo.odata2.api.client.batch.BatchQueryPart;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeFacade;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeKind;
import org.apache.olingo.odata2.api.edm.provider.EdmProvider;
import org.apache.olingo.odata2.api.ep.EntityProvider;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.exception.ODataMessageException;
import org.apache.olingo.odata2.api.processor.ODataRequest;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.api.processor.ODataSingleProcessor;
import org.apache.olingo.odata2.api.rt.RuntimeDelegate;
import org.apache.olingo.odata2.api.uri.ExpandSelectTreeNode;
import org.apache.olingo.odata2.api.uri.UriParser;
import org.apache.olingo.odata2.core.ODataRequestImpl;
import org.apache.olingo.odata2.core.ODataRequestImpl.ODataRequestBuilderImpl;
import org.apache.olingo.odata2.core.ODataResponseImpl;
import org.apache.olingo.odata2.core.ODataResponseImpl.ODataResponseBuilderImpl;
import org.apache.olingo.odata2.core.batch.BatchChangeSetImpl;
import org.apache.olingo.odata2.core.batch.BatchChangeSetImpl.BatchChangeSetBuilderImpl;
import org.apache.olingo.odata2.core.batch.BatchChangeSetPartImpl;
import org.apache.olingo.odata2.core.batch.BatchChangeSetPartImpl.BatchChangeSetRequestBuilderImpl;
import org.apache.olingo.odata2.core.batch.BatchQueryPartImpl;
import org.apache.olingo.odata2.core.batch.BatchQueryPartImpl.BatchQueryRequestBuilderImpl;
import org.apache.olingo.odata2.core.batch.BatchResponsePartImpl;
import org.apache.olingo.odata2.core.batch.BatchResponsePartImpl.BatchResponsePartBuilderImpl;
import org.apache.olingo.odata2.core.edm.EdmSimpleTypeFacadeImpl;
import org.apache.olingo.odata2.core.edm.provider.EdmImplProv;
import org.apache.olingo.odata2.core.edm.provider.EdmxProvider;
import org.apache.olingo.odata2.core.ep.ProviderFacadeImpl;
import org.apache.olingo.odata2.core.exception.MessageService;
import org.apache.olingo.odata2.core.processor.ODataSingleProcessorService;
import org.apache.olingo.odata2.core.uri.ExpandSelectTreeNodeImpl;
import org.apache.olingo.odata2.core.uri.ExpandSelectTreeNodeImpl.ExpandSelectTreeNodeBuilderImpl;
import org.apache.olingo.odata2.core.uri.UriParserImpl;

/* JADX INFO: loaded from: classes5.dex */
public class RuntimeDelegateImpl extends RuntimeDelegate.RuntimeDelegateInstance {
    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected ODataResponse.ODataResponseBuilder createODataResponseBuilder() {
        return new ODataResponseImpl().new ODataResponseBuilderImpl();
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected EdmSimpleType getEdmSimpleType(EdmSimpleTypeKind edmSimpleTypeKind) {
        return EdmSimpleTypeFacadeImpl.getEdmSimpleType(edmSimpleTypeKind);
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected UriParser getUriParser(Edm edm) {
        return new UriParserImpl(edm);
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected EdmSimpleTypeFacade getSimpleTypeFacade() {
        return new EdmSimpleTypeFacadeImpl();
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected Edm createEdm(EdmProvider edmProvider) {
        return new EdmImplProv(edmProvider);
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected EntityProvider.EntityProviderInterface createEntityProvider() {
        return new ProviderFacadeImpl();
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected ODataService createODataSingleProcessorService(EdmProvider edmProvider, ODataSingleProcessor oDataSingleProcessor) {
        return new ODataSingleProcessorService(edmProvider, oDataSingleProcessor);
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected EdmProvider createEdmProvider(InputStream inputStream, boolean z) throws EntityProviderException {
        return new EdmxProvider().parse(inputStream, z);
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected BatchResponsePart.BatchResponsePartBuilder createBatchResponsePartBuilder() {
        return new BatchResponsePartImpl().new BatchResponsePartBuilderImpl();
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected ODataRequest.ODataRequestBuilder createODataRequestBuilder() {
        return new ODataRequestImpl().new ODataRequestBuilderImpl();
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected BatchChangeSet.BatchChangeSetBuilder createBatchChangeSetBuilder() {
        return new BatchChangeSetImpl().new BatchChangeSetBuilderImpl();
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected BatchQueryPart.BatchQueryPartBuilder createBatchQueryRequestBuilder() {
        return new BatchQueryPartImpl().new BatchQueryRequestBuilderImpl();
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    protected BatchChangeSetPart.BatchChangeSetPartBuilder createBatchChangeSetRequest() {
        return new BatchChangeSetPartImpl().new BatchChangeSetRequestBuilderImpl();
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    public ExpandSelectTreeNode.ExpandSelectTreeNodeBuilder createExpandSelectTreeNodeBuilder() {
        return new ExpandSelectTreeNodeImpl().new ExpandSelectTreeNodeBuilderImpl();
    }

    @Override // org.apache.olingo.odata2.api.rt.RuntimeDelegate.RuntimeDelegateInstance
    public String extractExceptionMessage(ODataMessageException oDataMessageException) {
        return MessageService.getMessage(Locale.ENGLISH, oDataMessageException.getMessageReference()).getText();
    }
}
