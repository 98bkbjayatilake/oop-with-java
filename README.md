# Java Memory Allocation: Heap and Stack (OOP Fundamentals)
<p align="justify">
This repository is part of my <strong>self-learning journey in Java Object-Oriented Programming</strong>, based on lecture videos and materials I previously downloaded from the <em>Ultimate Java Mastery Series</em> by Code with Mosh.
</p>

<p align="justify">
Although I currently do not have access to the platform or an official course certificate, I am continuing my learning independently by carefully following the instructor’s explanations from the downloaded content.
<p>

<p align="justify">
This README explains what happens under the hood when an object is created in Java, focusing on <strong>stack and heap memory allocation</strong>, based on the <strong>Classes → Memory Allocation</strong> topic of Ultimate Java Part 2: Object-Oriented Programming, and reinforced with my own understanding.
</p>

***

<h2>Java Memory Areas</h2>

<p>
Java manages <strong>two main areas of memory</strong>:
</p>

<ol>
  <li>
    <strong>Heap</strong>
    <ul>
      <li>Stores objects</li>
      <li>Objects live longer than method execution</li>
      <li>Memory is managed automatically by Java</li>
    </ul>
  </li>

  <li>
    <strong>Stack</strong>
    <ul>
      <li>Stores primitive variables</li>
      <li>Stores short-lived variables</li>
      <li>Stores references to objects in the heap</li>
      <li>Variables are removed as soon as a method finishes execution</li>
    </ul>
  </li>
</ol>

***

<h2>Visual Overview of Heap and Stack</h2>

![Heap and Stack Diagram](images/java-heap-stack-diagram.png)

***
<h2>What happens step by step</h2>

Consider the following code:
```java
package org.classes;
public class Main {
    public static void main(String[] args) {
        var textBox1= new TextBox();
    }
}
```
<ol>
  <li>
       <strong>Java runtime evaluates the right-hand side first</strong> 
       <br>
       <code>new TextBox();</code>
  </li>
  <li>
        A<strong> new TextBox object is created</strong>
        <ul>
          <li>The object is stored in the <strong>heap</strong></li>
          <li>Assume its memory address is <strong>100</strong></li>
        </ul>
  </li>
  <li>
       Java runtime evaluates the left-hand side
       <br>
       <code>var textBox1;</code>
  </li>
  <li>
     Memory is allocated on the <strong>stack</strong>
     <ul>
        <li>The variable <code>textBox1</code> is created</li>
        <li>It stores <strong>the address (100)</strong> of the object in the heap </li>
     </ul>
  </li>
</ol>

<p align="justify">
So <code>textBox1</code> does not store the object itself. 
It stores a <strong>reference(address)</strong> to the object in the heap.
</p>

This is why objects in java are called <strong>references types</strong>.

***
<h2>Reference Types vs Primitive Types</h2>

<strong>Reference Types</strong>
    <ul>
      <li>Store <em>addresses of objects</em></li>
      <li>Objects lives in the <em>heap</em></li>
      <li>Variables lives in the <em>stack</em></li>
   </ul>

<strong>Primitive Types</strong>
    <ul>
      <li>Store <em>actual values</em></li>
      <li>Store <em>directly in the stack</em></li>
      <li>Examples :<code>int</code> ,<code>boolean</code>,<code>char</code> </li>
   </ul>

Example
<br><br>
int x = 10;
   <ul>
      <li><code>x</code> is stored in the stack</li>
      <li>Value <code>10</code> is stored directly in that memory location</li>
   </ul>

***
<h2>Multiple References to the Same Object</h2>

```java
package org.classes;
public class Main {
    public static void main(String[] args) {
        var textBox1 = new TextBox();
        var textBox2 = textBox1;
    }
}
```

<strong>What happens here?</strong>

<ul>
<li>Only <strong>one TextBox object</strong> is created in the heap</li>
<li>Both <code>textBox1</code> and <code>textBox2</code> :</li>
       <ul>
        <li>Exist in the stack</li>
        <li>Store the <strong>same address</strong>(e.g, 100)</li>   
       </ul>
</ul>

![Heap and Stack Diagram Object Reference](images/java-heap-stack-diagram-object-references.png)

So:
<ul>
<li>We do <strong>not</strong> have two objects</li>
<li>We have <strong>two references pointing to the same object</strong></li>
</ul>

***
<h2>Modifying the object Through one Reference</h2>
TextBox.java

```java
package org.classes;
public class TextBox {
    public String text = "";
    public void setText(String text){
       this.text = text;
    }
    public void clear(){
        text = "";
    }
}
```
Main.java

```java
package org.classes;
public class Main {
    public static void main(String[] args) {
        var textBox1 = new TextBox();
        var textBox2 = textBox1;
        textBox2.setText("Hello World");
        System.out.println(textBox1.text);
    }
}
```
<strong>Explanation</strong>:
<ul>
<li><code>textBox2</code> modifies the object</li>
<li>Since both references point to the <strong>same object</strong></li>
<li>The change is visible through <code>textBox1</code></li>
</ul>

<strong>Output</strong>:
<br>
Hello World<br>
<br>
This proves that <strong>both variables reference the same object in memory</strong>.

***
<h2> Memory Deallocation in Java </h2>
<p align="justify">
Unlike languages such as <strong> C++ </strong>, Java developers do <strong>not</strong> manually deallocate memory.
</p>
<strong>What happens when we exit a method?</strong>
<ul>
<li> All variables in the <strong>stack</strong> are immediately removed</li>
<li>In this example:</li>
    <ul>
    <li><code>textBox1</code></li>
    <li><code>textBox2</code></li>
    </ul>
<li>Both are removed when <code>main()</code> finishes execution</li>
</ul>
Now the object in the heap has:
<ul>
<li><strong>No references pointing to it</strong></li>
</ul>

***
<h2>Garbage Collection</h2>
<p align="justify">
Java uses <strong>automatic memory management</strong> through a component called the <strong>Garbage Collector (GC)</strong>, which is part of the <strong>Java Virtual Machine (JVM)</strong>.
</p>
<strong>How Garbage Collection works</strong>:
<ul>
<li>The Garbage Collector continuously monitors objects stored in the <strong>heap memory</strong></li>
<li>When an object is <strong>no longer referenced</strong> by any part of the program</li>
<li>And becomes <strong>unreachable</strong></li>
<li>The Garbage Collector automatically reclaims the memory used by that object by removing it from the heap.</li>
</ul>
This automatic memory cleanup process is known as <strong>Garbage Collection</strong>.

<strong>Key Points</strong>
<ul>
<li>Developers do <em>not manually delete objects</em> in java</li>
<li>Memory management is handled <em>automatically by the JVM</em></li>
<li>The Garbage Collector runs in the background using <em>JVM-managed threads</em></li>
<li>Garbage Collection helps prevent <em>memory leaks</em> and improves application stability</li>
</ul>