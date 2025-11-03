package com.example.sis3app
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.sis3app.databinding.FragmentABinding

class FragmentA : Fragment() {

    private var _binding: FragmentABinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentABinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonSend.setOnClickListener {
            val action = FragmentADirections.actionFragmentAToFragmentB("Hello from Fragment A!")
            findNavController().navigate(action)
        }

        binding.recyclerViewContent.layoutManager =
            androidx.recyclerview.widget.LinearLayoutManager(requireContext())

        binding.recyclerViewContent.adapter = ContentAdapter(
            imageUrl = "https://c8.alamy.com/comp/MR0G79/random-pictures-MR0G79.jpg",
            contentText = "Hybrid Optimization for Artificial Intelligence: Enhanced Numerical Experiments Report\n" +
                    "\n" +
                    "1. Introduction\n" +
                    "In the rapidly evolving field of machine learning, optimizing model performance is essential. One promising strategy is hybrid optimization, which combines convex and non-convex techniques to enhance training efficiency, model accuracy, and generalization. This article explores the practical implementation of hybrid optimization using Adam and Stochastic Gradient Descent (SGD) on neural networks. We focus on empirical evidence gathered through numerical experiments to evaluate its effectiveness, especially on benchmark datasets such as Fashion MNIST. By leveraging the strengths of both optimizers, we aim to strike a balance between fast convergence and robust generalization, offering a more adaptable and efficient training process.\n" +
                    "1.1 Objective of the Numerical Experiments\n" +
                    "The main objective of this research is to determine whether hybrid optimization enhances the performance of neural networks. The specific goals include improving convergence speed, reducing training loss, enhancing test accuracy, and ensuring better generalization. We also investigate the adaptability and stability of switching between optimizers during training.\n" +
                    "1.2\tHybrid Optimization Concept\n" +
                    "Hybrid optimization refers to using multiple optimization strategies during different stages of model training. Initially, fast-converging convex optimizers such as Adam are used to reach a reasonable loss quickly. Later, the training switches to non-convex optimizers like SGD, which provide better generalization. This approach leverages the benefits of both techniques: the speed and adaptivity of Adam with the generalization and simplicity of SGD.\n" +
                    "1.3\tGlossary\n" +
                    "•\tArtificial Intelligence (AI): Computer systems that perform tasks requiring human intelligence, like learning and decision-making.\n" +
                    "•\tConvex Optimization: A method with a single global minimum, known for fast and stable convergence.\n" +
                    "•\tNon-Convex Optimization: Involves multiple minima; more flexible but harder to solve.\n" +
                    "•\tHybrid Optimization: Combines convex (e.g., Adam) and non-convex (e.g., SGD) methods to enhance training.\n" +
                    "•\tAdam Optimizer: Adaptive optimizer that adjusts learning rates per parameter; effective in early training.\n" +
                    "•\tStochastic Gradient Descent (SGD): Simple, stable optimizer ideal for refining models late in training.\n" +
                    "•\tFashion MNIST: Dataset of 28x28 grayscale clothing images used for classification tasks.\n" +
                    "•\tEntropy: Measure of uncertainty or randomness in optimization updates.\n" +
                    "•\tRate-Distortion Theory: Trade-off concept between data compression and information accuracy.\n" +
                    "47.\tPardalos, P. M., & Uryasev, S. (Eds.). (2001). Nonconvex optimization and its applications (Vol. 50). Springer.\n" +
                    "48.\tGao, D. Y., & Strang, G. (2000). Duality principles in nonconvex systems: Theory, methods and applications. Springer.\n" +
                    "49.\tBorwein, J. M., & Lewis, A. S. (2006). Convex analysis and nonlinear optimization: Theory and examples (2nd ed.). Springer.\n" +
                    "50.\tRodríguez, J. A. (2019). Nonlinear optimization. Springer.\n"
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
