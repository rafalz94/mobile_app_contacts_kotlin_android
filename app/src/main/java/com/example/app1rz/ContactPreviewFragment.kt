package com.example.app1rz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.app1rz.databinding.FragmentContactPreviewBinding

class ContactPreviewFragment : Fragment() {

    private val args: ContactPreviewFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ) = FragmentContactPreviewBinding.inflate(inflater, container, false).apply {
        composeView.setViewCompositionStrategy(DisposeOnViewTreeLifecycleDestroyed)
        val contact = sampleContactList.getOrNull(args.contactIndex)
        composeView.setContent {
            MaterialTheme {
                if (contact != null) {
                    ContactDetailsScreen(
                        contact = contact,
                        onBackClick = { findNavController().popBackStack() }
                    )
                }
            }
        }
    }.root
}
