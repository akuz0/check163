/*
 * Copyright 2006-2016 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.consol.citrus.samples.todolist;

import org.citrusframework.TestActionSupport;
import org.citrusframework.annotations.CitrusTest;
import org.citrusframework.http.client.HttpClient;
import org.citrusframework.testng.spring.TestNGCitrusSpringSupport;
import org.apache.hc.core5.http.ContentType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Test;


/**
 * @author Christoph Deppisch
 */

/*
org.citrusframework.exceptions.TestCaseFailedException: Values not equal for header element 'citrus_http_reason_phrase', expected 'INTERNAL_SERVER_ERROR' but was 'OK'

at org.citrusframework.DefaultTestCase.executeAction(DefaultTestCase.java:250)
at org.citrusframework.DefaultTestCaseRunner.run(DefaultTestCaseRunner.java:173)
at org.citrusframework.testng.spring.TestNGCitrusSpringSupport.run(TestNGCitrusSpringSupport.java:317)
at org.citrusframework.TestActionRunner.$(TestActionRunner.java:54)
at com.consol.citrus.samples.todolist.TodoListIT.testSslConnectivity(TodoListIT.java:47)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.citrusframework.util.ReflectionHelper.invokeMethod(ReflectionHelper.java:220)
at org.citrusframework.testng.TestNGHelper.lambda$invokeTestMethod$1(TestNGHelper.java:82)
at org.citrusframework.common.DefaultTestLoader.lambda$doLoad$1(DefaultTestLoader.java:137)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
at org.citrusframework.common.DefaultTestLoader.doLoad(DefaultTestLoader.java:137)
at org.citrusframework.common.DefaultTestLoader.load(DefaultTestLoader.java:92)
at org.citrusframework.testng.TestNGHelper.invokeTestMethod(TestNGHelper.java:83)
at org.citrusframework.testng.spring.TestNGCitrusSpringSupport.run(TestNGCitrusSpringSupport.java:156)
at org.citrusframework.testng.spring.TestNGCitrusSpringSupport.run(TestNGCitrusSpringSupport.java:88)
at org.testng.internal.invokers.MethodInvocationHelper.invokeHookable(MethodInvocationHelper.java:274)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:679)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:995)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
at org.testng.TestRunner.privateRun(TestRunner.java:741)
at org.testng.TestRunner.run(TestRunner.java:616)
at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
at org.testng.SuiteRunner.run(SuiteRunner.java:312)
at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
at org.testng.TestNG.runSuites(TestNG.java:1112)
at org.testng.TestNG.run(TestNG.java:1079)
at com.intellij.rt.testng.IDEARemoteTestNG.run(IDEARemoteTestNG.java:65)
at com.intellij.rt.testng.RemoteTestNGStarter.main(RemoteTestNGStarter.java:105)
Caused by: org.citrusframework.exceptions.ValidationException: Values not equal for header element 'citrus_http_reason_phrase', expected 'INTERNAL_SERVER_ERROR' but was 'OK'
at org.citrusframework.validation.DefaultHeaderValidator.validateHeader(DefaultHeaderValidator.java:84)
at org.citrusframework.validation.DefaultMessageHeaderValidator.validateMessage(DefaultMessageHeaderValidator.java:119)
at org.citrusframework.validation.DefaultMessageHeaderValidator.validateMessage(DefaultMessageHeaderValidator.java:44)
at org.citrusframework.validation.AbstractMessageValidator.validateMessage(AbstractMessageValidator.java:43)
at org.citrusframework.actions.ReceiveMessageAction.validateMessage(ReceiveMessageAction.java:307)
at org.citrusframework.actions.ReceiveMessageAction.doExecute(ReceiveMessageAction.java:203)
at org.citrusframework.actions.AbstractTestAction.execute(AbstractTestAction.java:58)
at org.citrusframework.DefaultTestCase.executeAction(DefaultTestCase.java:242)
	... 38 more
*/

public class TodoListIT extends TestNGCitrusSpringSupport implements TestActionSupport {

    @Autowired
    private HttpClient todoClient;

    @Test
    @CitrusTest
    public void testSslConnectivity() {
        $(http()
            .client(todoClient)
            .send()
            .get("/todo")
            .message()
            .accept(ContentType.APPLICATION_XML.getMimeType()));

        $(http()
            .client(todoClient)
            .receive()
            .response(HttpStatus.INTERNAL_SERVER_ERROR));
    }

}
